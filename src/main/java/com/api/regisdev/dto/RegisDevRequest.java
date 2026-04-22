package com.api.regisdev.dto;

public class RegisDevRequest {

    private String data;

    public RegisDevRequest() {}

    public RegisDevRequest(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
