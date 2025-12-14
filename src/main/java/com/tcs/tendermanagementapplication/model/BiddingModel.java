package com.tcs.tendermanagementapplication.model;


import jakarta.persistence.*;

@Entity
public class BiddingModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private Integer biddingId;

    private  String projectName = "Mtero Phase V 2025";

    private Double bidAmount;

    private Double yearsToComplete;

    private String dateOfBidding;

    private String status = "pending";

    private Integer bidderId;

    public BiddingModel() {
    }

    public BiddingModel(Double bidAmount, Integer bidderId, Integer biddingId, String dateOfBidding, Integer id, String projectName, String status, Double yearsToComplete) {
        this.bidAmount = bidAmount;
        this.bidderId = bidderId;
        this.biddingId = biddingId;
        this.dateOfBidding = dateOfBidding;
        this.id = id;
        this.projectName = projectName;
        this.status = status;
        this.yearsToComplete = yearsToComplete;
    }

    public Double getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(Double bidAmount) {
        this.bidAmount = bidAmount;
    }

    public Integer getBidderId() {
        return bidderId;
    }

    public void setBidderId(Integer bidderId) {
        this.bidderId = bidderId;
    }

    public Integer getBiddingId() {
        return biddingId;
    }

    public void setBiddingId(Integer biddingId) {
        this.biddingId = biddingId;
    }

    public String getDateOfBidding() {
        return dateOfBidding;
    }

    public void setDateOfBidding(String dateOfBidding) {
        this.dateOfBidding = dateOfBidding;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getYearsToComplete() {
        return yearsToComplete;
    }

    public void setYearsToComplete(Double yearsToComplete) {
        this.yearsToComplete = yearsToComplete;
    }
}

