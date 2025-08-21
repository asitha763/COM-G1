package com.example.portal.web.dto;

public class ClientInfoResponse {
    private Long draftId;
    private String status;

    public ClientInfoResponse() {}
    public ClientInfoResponse(Long draftId, String status) {
        this.draftId = draftId;
        this.status = status;
    }

    public Long getDraftId() { return draftId; }
    public void setDraftId(Long draftId) { this.draftId = draftId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

