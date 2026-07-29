class Vehicle {
    String brand;
    int speed;
}

class Car extends Vehicle {
    String model;
}

class ElectricCar extends Car {
    int batteryCapacity;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Model: " + model);
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }

    public static void main(String[] args) {
        ElectricCar e = new ElectricCar();

        e.brand = "Tesla";
        e.speed = 250;
        e.model = "Model 3";
        e.batteryCapacity = 75;

        e.display();
    }
}