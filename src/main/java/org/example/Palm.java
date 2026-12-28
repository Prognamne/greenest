package org.example;


public class Palm extends Plant {

    public Palm(String name, double length) {
        super(name, length);

    }
    @Override
    public double CalculateLiquid(){
        return 0.5 * getLength();
    }
}


