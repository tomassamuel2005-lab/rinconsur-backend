package com.duoc.rinconsur_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "access_records")
public class AccessRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(1)
    @Max(4)
    @Column(name = "access_id", nullable = false)
    private Integer accessId;

    @NotBlank
    @Column(name = "client_type", nullable = false, length = 20)
    private String clientType;

    @NotBlank
    @Column(name = "age_range", nullable = false, length = 20)
    private String ageRange;

    @NotNull
    @Column(nullable = false)
    private Long timestamp;

    @Column(name = "formatted_date", length = 40)
    private String formattedDate;

    public AccessRecord() {}

    public AccessRecord(Long id, Integer accessId, String clientType, String ageRange, Long timestamp, String formattedDate) {
        this.id = id;
        this.accessId = accessId;
        this.clientType = clientType;
        this.ageRange = ageRange;
        this.timestamp = timestamp;
        this.formattedDate = formattedDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getAccessId() { return accessId; }
    public void setAccessId(Integer accessId) { this.accessId = accessId; }
    public String getClientType() { return clientType; }
    public void setClientType(String clientType) { this.clientType = clientType; }
    public String getAgeRange() { return ageRange; }
    public void setAgeRange(String ageRange) { this.ageRange = ageRange; }
    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
    public String getFormattedDate() { return formattedDate; }
    public void setFormattedDate(String formattedDate) { this.formattedDate = formattedDate; }
}