package oal.hackathon.keytermauditassist.service;

import oal.hackathon.keytermauditassist.model.OrderingDocument;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class KeyTermAudiAssistService {

    private Map<String, OrderingDocument> documentMap = new HashMap<>();

    @PostConstruct
    public void init() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            ClassPathResource resource = new ClassPathResource("data.json");
            InputStream inputStream = resource.getInputStream();

            List<OrderingDocument> documents = mapper.readValue(
                    inputStream,
                    new TypeReference<List<OrderingDocument>>() {}
            );

            for (OrderingDocument doc : documents) {
                documentMap.put(doc.getOdNumber(), doc);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public OrderingDocument getOrderingDocument(String odNumber) {
        return documentMap.get(odNumber);
    }
}