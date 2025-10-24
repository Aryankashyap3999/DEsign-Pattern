package org.example;

public class XUV300 extends Car {
    public EngineStrategy engine;

    public XUV300(EngineStrategy strategy) {
        this.engine = strategy;
    }

    public void  getBattery() {
        this.engine.getFuel();
    }
}
