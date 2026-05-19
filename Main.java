// Superclass
class Vehicle {
    public void move() {
        System.out.println("Kendaraan bergerak");
    }
}

// Subclass Car
class Car extends Vehicle {
    @Override
    public void move() {
        System.out.println("Mobil melaju di jalan Tol Cikampek");
    }
}

// Subclass Motorcycle
class Motorcycle extends Vehicle {
    @Override
    public void move() {
        System.out.println("Motor melintas dengan cepat di Jalan Sudirman");
    }
}

// Subclass Bicycle
class Bicycle extends Vehicle {
    @Override
    public void move() {
        System.out.println("Sepeda bergerak santai di Taman Monas");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Demo array polymorphic
        Vehicle[] vehicles = {
            new Car(),
            new Motorcycle(),
            new Bicycle()
        };

        // Menjalankan method move()
        for (Vehicle v : vehicles) {
            v.move();
        }
    }
}