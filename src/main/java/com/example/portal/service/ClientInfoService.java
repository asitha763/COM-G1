package com.example.portal.service;

import com.example.portal.domain.Address;
import com.example.portal.domain.AgreementDraft;
import com.example.portal.domain.Client;
import com.example.portal.repository.AgreementDraftRepository;
import com.example.portal.web.dto.ClientInfoRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientInfoService {

    private final AgreementDraftRepository draftRepository;

    public ClientInfoService(AgreementDraftRepository draftRepository) {
        this.draftRepository = draftRepository;
    }

    @Transactional
    public AgreementDraft saveDraft(ClientInfoRequest request) {
        AgreementDraft draft = new AgreementDraft();

        Client client = new Client();
        client.setFirstName(request.getFirstName());
        client.setLastName(request.getLastName());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());

        Address address = new Address();
        address.setStreet(request.getStreetAddress());
        address.setCity(request.getCity());
        address.setProvince(request.getProvince());
        address.setZipCode(request.getZipCode());

        draft.setClient(client);
        draft.setProjectAddress(address);
        draft.setPreferredContact(request.getContactMethod());
        draft.setBestTimeToCall(request.getBestTimeToCall());
        draft.setStatus("DRAFT");

        return draftRepository.save(draft);
    }

    @Transactional
    public AgreementDraft submitStep(ClientInfoRequest request) {
        AgreementDraft draft = saveDraft(request);
        draft.setStatus("SUBMITTED");
        return draftRepository.save(draft);
    }
}

