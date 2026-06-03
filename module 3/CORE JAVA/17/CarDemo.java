class Car {

    String make;
    String model;
    int year;

    void displayDetails() {

        System.out.println("Car Make: " + make);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year: " + year);

    }
}

public class CarDemo {

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.make = "Toyota";
        car1.model = "Camry";
        car1.year = 2022;

        Car car2 = new Car();

        car2.make = "Honda";
        car2.model = "City";
        car2.year = 2021;

        System.out.println("Car 1 Details:");
        car1.displayDetails();

        System.out.println();

        System.out.println("Car 2 Details:");
        car2.displayDetails();

    }
}