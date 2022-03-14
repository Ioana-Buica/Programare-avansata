package com.company;

import java.util.Map;

public class Switch extends Node  {

    public Switch() {
    }

    // constructors
    public Switch(Map<Node, Integer> cost, String name) {
        super(cost, name);
    }
    public Switch(Map<Node, Integer> cost) {
        super(cost);
    }
    public Switch(String name) {
        super(name);
    }
}

