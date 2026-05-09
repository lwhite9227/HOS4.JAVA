package com.mycompany.app.main;

import com.mycompany.app.models.Car;

public class VehicleApp {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry");
        myCar.displayInfo();
        myCar.start();
        myCar.stop();
    }
}