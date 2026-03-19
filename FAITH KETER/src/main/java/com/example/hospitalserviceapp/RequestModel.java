package com.example.hospitalserviceapp;

public class RequestModel {
    private String serviceName, ward, bed;

    public RequestModel(String serviceName, String ward, String bed) {
        this.serviceName = serviceName;
        this.ward = ward;
        this.bed = bed;
    }

    public String getServiceName() { return serviceName; }
    public String getWard() { return ward; }
    public String getBed() { return bed; }
}