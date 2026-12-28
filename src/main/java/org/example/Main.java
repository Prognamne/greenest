package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {



        Palm laura= new Palm("Laura", 5);
        System.out.println(laura.getName());
        Palm olof= new Palm( "Olof", 1);
        System.out.println("Name: " + olof.getName());
        System.out.println("Length: "  +olof.getLength()+ "m");
        Cactus igge= new Cactus("Igge" ,0.2);
        System.out.println("Name: " + igge.getName() +   "\nLength: " + igge.getLength() );
        Carnivorous meatloaf= new Carnivorous("Meatloaf", 0.7);
        System.out.println("Name: "+ meatloaf.getName() + "\nLength: " + meatloaf.getLength());
        System.out.println(laura.CalculateLiquid());
        System.out.println(igge.CalculateLiquid());
        System.out.println(meatloaf.CalculateLiquid());
    }
}