package models;

import interfaces.Drivable;

public class Car extends Vehicle implements Drivable {
    private String model;

    public Car(String brand, String model) {
        super(brand);
        this.model = model;
    }

    
    public void  start() {
        System.out.println(model + " is starting.");
    }

    public void stop() {
        System.out.println(model + " is stopping.");
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
    }
}