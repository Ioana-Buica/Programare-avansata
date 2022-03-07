package com.company;

public class Router extends Node implements Identifiable{
    protected int ip = 0;
    public Router(String name) {
        super(name, "Router");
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

    public void printf(){
        System.out.println("Node{" +
                "name='" + this.name + '\'' +
                ", type='" + type + '\''
                + ",ip=" + this.ip + "}");
    }

}
