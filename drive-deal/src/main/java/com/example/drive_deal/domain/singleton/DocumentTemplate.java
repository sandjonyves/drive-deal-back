// DocumentTemplate.java
package com.example.drive_deal.domain.singleton;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
public class DocumentTemplate {
    private String id;
    private DocumentType type;
    private String title;
    private String content; // Template HTML/XML
    private Map<String, String> placeholders; // {{client_name}}, {{vehicle_model}}, etc.
    private LocalDateTime lastUpdated;
    
    public DocumentTemplate(DocumentType type, String title, String content) {
        this.id = type.name() + "_TEMPLATE";
        this.type = type;
        this.title = title;
        this.content = content;
        this.placeholders = new HashMap<>();
        this.lastUpdated = LocalDateTime.now();
        initializePlaceholders();
    }
    
    private void initializePlaceholders() {
        switch (type) {
            case REGISTRATION_REQUEST:
                placeholders.put("{{client_name}}", "");
                placeholders.put("{{client_address}}", "");
                placeholders.put("{{vehicle_model}}", "");
                placeholders.put("{{vehicle_vin}}", "");
                placeholders.put("{{registration_date}}", "");
                break;
            case TRANSFER_CERTIFICATE:
                placeholders.put("{{seller_name}}", "");
                placeholders.put("{{buyer_name}}", "");
                placeholders.put("{{vehicle_details}}", "");
                placeholders.put("{{sale_price}}", "");
                placeholders.put("{{sale_date}}", "");
                break;
            case ORDER_FORM:
                placeholders.put("{{order_id}}", "");
                placeholders.put("{{client_info}}", "");
                placeholders.put("{{vehicle_list}}", "");
                placeholders.put("{{total_amount}}", "");
                placeholders.put("{{order_date}}", "");
                break;
            case INVOICE:
                placeholders.put("{{invoice_number}}", "");
                placeholders.put("{{billing_info}}", "");
                placeholders.put("{{items_table}}", "");
                placeholders.put("{{subtotal}}", "");
                placeholders.put("{{taxes}}", "");
                placeholders.put("{{total}}", "");
                break;
        }
    }
    
    public String generateDocument(Map<String, String> data) {
        String generated = content;
        for (Map.Entry<String, String> entry : data.entrySet()) {
            generated = generated.replace(entry.getKey(), entry.getValue());
        }
        return generated;
    }
}