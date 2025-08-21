package com.example.portal.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "agreement_drafts")
public class AgreementDraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToOne(optional = false, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address projectAddress;

    @Column(name = "preferred_contact", length = 20, nullable = false)
    private String preferredContact; // email | phone | both

    @Column(name = "best_time_to_call", length = 20)
    private String bestTimeToCall; // morning | afternoon | evening | anytime

    @Column(name = "status", length = 30, nullable = false)
    private String status = "DRAFT"; // DRAFT, SUBMITTED

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt = OffsetDateTime.now();

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Client getClient() { return client; }

    public void setClient(Client client) { this.client = client; }

    public Address getProjectAddress() { return projectAddress; }

    public void setProjectAddress(Address projectAddress) { this.projectAddress = projectAddress; }

    public String getPreferredContact() { return preferredContact; }

    public void setPreferredContact(String preferredContact) { this.preferredContact = preferredContact; }

    public String getBestTimeToCall() { return bestTimeToCall; }

    public void setBestTimeToCall(String bestTimeToCall) { this.bestTimeToCall = bestTimeToCall; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public OffsetDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}

