package com.company;

import java.util.Objects;

public class Computer extends Node implements Identifiable, Storage {
    public String address;
    private int storageCapacity;

    // constructors
    public Computer() {
    }
    public Computer(String name) {
        super(name);
    }

    // getters
    public String getAddress() {
        return this.address;
    }
    public int getStorageCapacity() {
        return this.storageCapacity;
    }

    // setters
    public void setAddress(String address) {
        this.address = address;
    }
    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public void printf() {
        System.out.println("Node{name='" + this.name + "',ip='" + this.address + "',memory=" + this.storageCapacity + "}");
    }

}
