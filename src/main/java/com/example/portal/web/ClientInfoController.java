package com.example.portal.web;

import com.example.portal.domain.AgreementDraft;
import com.example.portal.service.ClientInfoService;
import com.example.portal.web.dto.ClientInfoRequest;
import com.example.portal.web.dto.ClientInfoResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client-info")
@CrossOrigin(origins = "*")
public class ClientInfoController {

    private final ClientInfoService service;

    public ClientInfoController(ClientInfoService service) {
        this.service = service;
    }

    @PostMapping("/draft")
    public ResponseEntity<ClientInfoResponse> saveDraft(@Valid @RequestBody ClientInfoRequest request) {
        AgreementDraft saved = service.saveDraft(request);
        return ResponseEntity.ok(new ClientInfoResponse(saved.getId(), saved.getStatus()));
    }

    @PostMapping("/submit")
    public ResponseEntity<ClientInfoResponse> submit(@Valid @RequestBody ClientInfoRequest request) {
        AgreementDraft saved = service.submitStep(request);
        return ResponseEntity.ok(new ClientInfoResponse(saved.getId(), saved.getStatus()));
    }
}

