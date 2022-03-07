package com.company;

public class Computer extends Node implements Identifiable,Storage {
    protected int ip = 0;
    protected int memory = 0;

    public Computer(String name) {
        super(name, "Computer");
    }

    @Override
    public void identifiedByIps(int ip) {
        this.ip = ip;
    }
    public int getIp() {
        return ip;
    }
    public void setIp(int ip) {
        this.ip = ip;
    }

    @Override
    public void storeData(int memory) {
        this.memory = memory;
    }
    public int getMemory() {
        return memory;
    }
    public void setMemory(int memory) {
        this.memory = memory;
    }

    public void printf(){
        System.out.println("Node{" +
                "name='" + this.name + '\'' +
                ", type='" + type + '\''
                + ",ip=" + this.ip +
                ",memory=" + memory + "}");
    }
}
