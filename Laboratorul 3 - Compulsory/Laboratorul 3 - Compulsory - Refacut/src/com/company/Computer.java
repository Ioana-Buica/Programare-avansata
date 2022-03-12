package com.company;

public class Computer extends Node implements Identifiable,Storage {
    private String address;
    private int storageCapacity;

    // constructors
    public Computer() {
    }
    public Computer(String name) {
        super(name);
    }


    // For Identifiable.java
    @Override
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    // For Storage.java
    @Override
    public int getStorageCapacity() {
        return storageCapacity;
    }
    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public void printf(){
        System.out.println("Node{" +
                "name='" + this.name + '\'' +
                ",ip='" + this.address + '\'' +
                ",memory=" + this.storageCapacity + "}");
    }
}
