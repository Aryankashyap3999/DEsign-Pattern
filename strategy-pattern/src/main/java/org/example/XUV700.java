package org.example;

public class XUV700 extends Car {
    public EngineStrategy engine;

    public XUV700(EngineStrategy strategy) {
        this.engine = strategy;
    }

    public void  getPatrol() {
        this.engine.getFuel();
    }
}
