package org.example;

public class XUV400 extends Car {
    public EngineStrategy engine;

    public XUV400(EngineStrategy strategy) {
        this.engine = strategy;
    }

    public void  getPatrol() {
        this.engine.getFuel();
    }
}
