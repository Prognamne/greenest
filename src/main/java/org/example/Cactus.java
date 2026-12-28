package org.example;

public class Cactus extends Plant {

    public Cactus(String name, double length) {
        super(name, length);

    }
    @Override
    public double CalculateLiquid(){
        return 0.02 ;
    }

}
