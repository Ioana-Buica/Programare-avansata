package com.company;

import java.util.Map;

public class Router extends Node implements Identifiable{
    private String address;

    // constructors
    public Router() {
    }
    public Router(String name) {
        super(name);
        this.address = address;
    }
    public Router(String name, String address) {
        super(name);
        this.address = address;
    }

    // For Identifiable.java
    @Override
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public void printf(){
        System.out.println("Node{" +
                "name='" + this.name + '\'' +
                ",ip='" + this.address + '\'' + "}");
    }

}
