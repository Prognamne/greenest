package org.example;

public class Carnivorous extends Plant {

    public Carnivorous(String name, double length) {
        super(name, length);

    }
    @Override
    public double CalculateLiquid(){
        return 0.2 * getLength() + 0.1;
    }
}
