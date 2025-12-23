package oal.hackathon.keytermauditassist.controller;

import oal.hackathon.keytermauditassist.model.OrderingDocument;
import oal.hackathon.keytermauditassist.service.KeyTermAudiAssistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KeyTermAuditAssistController {

    @Autowired
    private KeyTermAudiAssistService service;

    @GetMapping("/od/{odNumber}")
    public ResponseEntity<OrderingDocument> getOrderingDocument(@PathVariable String odNumber) {
        OrderingDocument doc = service.getOrderingDocument(odNumber);
        if (doc != null) {
            return ResponseEntity.ok(doc);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/kt-info")
    public ResponseEntity<String> getKTInfo() {
        return ResponseEntity.ok("This endpoint provides information about how a KT is calculated");
    }
}