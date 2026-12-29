package org.example;
import java.util.List;
import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {

        List<Plant> flora = new ArrayList<>();
        flora.add(new Cactus("Igge ", 0.2));
        flora.add(new Palm("Laura ", 5));
        flora.add(new Carnivorous("Meatloaf", 0.7));
        flora.add(new Palm ("Olof", 1));

        for (Plant green : flora) {
            System.out.println("Name: " + green.getName());
            System.out.println("liquid: " + green.CalculateLiquid());
        }


    }
}