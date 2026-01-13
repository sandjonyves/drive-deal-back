// ClientService.java
package com.example.drive_deal.service;

import com.example.drive_deal.domain.composite.ClientComponent;
import com.example.drive_deal.domain.composite.ClientComposite;
import com.example.drive_deal.domain.composite.ClientLeaf;
import com.example.drive_deal.domain.composite.ClientAdapter;
import com.example.drive_deal.dto.ClientRequestDTO;
import com.example.drive_deal.dto.ClientResponseDTO;
import com.example.drive_deal.dto.CompanyStructureDTO;
import com.example.drive_deal.entity.*;
import com.example.drive_deal.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {
    
    private final ClientRepository clientRepository;
    private final ClientAdapter clientAdapter;
    
    @Transactional
    public ClientResponseDTO createClient(ClientRequestDTO request) {
        ClientEntity entity;
        
        switch (request.getClientType().toUpperCase()) {
            case "INDIVIDUAL":
                entity = createIndividualClient(request);
                break;
            case "COMPANY":
                entity = createCompanyClient(request);
                break;
            default:
                throw new IllegalArgumentException("Invalid client type: " + request.getClientType());
        }
        
        // Gérer la relation parent/enfant si c'est une filiale
        if (request.getParentCompanyId() != null) {
            CompanyClientEntity parent = clientRepository.findById(request.getParentCompanyId())
                .map(CompanyClientEntity.class::cast)
                .orElseThrow(() -> new IllegalArgumentException("Parent company not found"));
            
            if (entity instanceof CompanyClientEntity) {
                ((CompanyClientEntity) entity).setParentCompany(parent);
                parent.addSubsidiary(entity);
            }
        }
        
        ClientEntity savedEntity = clientRepository.save(entity);
        return mapToResponseDTO(savedEntity);
    }
    
    @Transactional
    public ClientResponseDTO addSubsidiary(Long parentCompanyId, ClientRequestDTO request) {
        if (!"COMPANY".equalsIgnoreCase(request.getClientType())) {
            throw new IllegalArgumentException("Subsidiary must be a COMPANY");
        }
        
        CompanyClientEntity parent = clientRepository.findById(parentCompanyId)
            .map(CompanyClientEntity.class::cast)
            .orElseThrow(() -> new IllegalArgumentException("Parent company not found"));
        
        CompanyClientEntity subsidiary = createCompanyClient(request);
        subsidiary.setParentCompany(parent);
        parent.addSubsidiary(subsidiary);
        
        clientRepository.save(subsidiary);
        clientRepository.save(parent);
        
        return mapToResponseDTO(subsidiary);
    }
    
    @Transactional(readOnly = true)
    public CompanyStructureDTO getCompanyStructure(Long companyId) {
        CompanyClientEntity company = clientRepository.findById(companyId)
            .map(CompanyClientEntity.class::cast)
            .orElseThrow(() -> new IllegalArgumentException("Company not found"));
        
        return buildStructureDTO(company, 0);
    }
    
    @Transactional(readOnly = true)
    public List<ClientResponseDTO> getSubsidiaries(Long parentId) {
        List<ClientEntity> subsidiaries = clientRepository.findSubsidiariesByParentId(parentId);
        return subsidiaries.stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    private IndividualClientEntity createIndividualClient(ClientRequestDTO request) {
        IndividualClientEntity entity = new IndividualClientEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setAddress(request.getAddress());
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setNationality(request.getNationality());
        return entity;
    }
    
    private CompanyClientEntity createCompanyClient(ClientRequestDTO request) {
        CompanyClientEntity entity = new CompanyClientEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setAddress(request.getAddress());
        entity.setCompanyId(request.getCompanyId());
        entity.setVatNumber(request.getVatNumber());
        return entity;
    }
    
    private ClientResponseDTO mapToResponseDTO(ClientEntity entity) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        dto.setPhone(entity.getPhone());
        dto.setAddress(entity.getAddress());
        
        if (entity instanceof IndividualClientEntity) {
            IndividualClientEntity individual = (IndividualClientEntity) entity;
            dto.setClientType("INDIVIDUAL");
            dto.setFirstName(individual.getFirstName());
            dto.setLastName(individual.getLastName());
            dto.setNationality(individual.getNationality());
        } else if (entity instanceof CompanyClientEntity) {
            CompanyClientEntity company = (CompanyClientEntity) entity;
            dto.setClientType("COMPANY");
            dto.setCompanyId(company.getCompanyId());
            dto.setVatNumber(company.getVatNumber());
            dto.setParentCompanyId(company.getParentCompany() != null ? 
                company.getParentCompany().getId() : null);
            
            // Calculer le discount flotte
            ClientComponent component = clientAdapter.adapt(company);
            if (component instanceof ClientComposite) {
                dto.setFleetDiscount(((ClientComposite) component).calculateFleetDiscount() * 100);
            }
        }
        
        return dto;
    }
    
    private CompanyStructureDTO buildStructureDTO(CompanyClientEntity company, int depth) {
        CompanyStructureDTO dto = new CompanyStructureDTO();
        dto.setCompanyId(company.getId());
        dto.setCompanyName(company.getName());
        dto.setEmail(company.getEmail());
        
        // Adapter et calculer
        ClientComposite composite = (ClientComposite) clientAdapter.adapt(company);
        dto.setTotalSubsidiaries(composite.getChildren().size());
        dto.setFleetDiscount(composite.calculateFleetDiscount() * 100);
        
        // Récursivement construire les filiales
        for (ClientEntity subsidiary : company.getSubsidiaries()) {
            if (subsidiary instanceof CompanyClientEntity) {
                dto.getSubsidiaries().add(buildStructureDTO((CompanyClientEntity) subsidiary, depth + 1));
            }
        }
        
        return dto;
    }
}