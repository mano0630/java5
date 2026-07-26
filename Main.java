class Car {
    String brand;
    String model;
    int price;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}

public class Main {
    public static void main(String[] args) {

        Car s1 = new Car();
        s1.brand = "Tesla";
        s1.model = "Roadster";
        s1.price = 200000000;

        Car s2 = new Car();
        s2.brand = "Maserati";
        s2.model = "GranTurismo";
        s2.price = 18000000;

        s1.display();
        s2.display();
    }
}