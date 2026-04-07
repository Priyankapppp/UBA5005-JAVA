 class Vechicle {
 void start(){
System.out.println("Vechnicle starts");
 }
 void start(String mode){
    System.out.println("Vechnicle starts with "+mode);
 }
 
}

// Subclass demonstrating method overriding
class Car extends Vechicle {
    // Overriding the start() method
    void start(){
        System.out.println("Car starts with ignition");
    }
    
    // Overloading the start method further
    void start(String mode, int speed){
        System.out.println("Car starts with "+mode+" at speed "+speed);
    }
}

// Main class to demonstrate overloading and overriding
public class OverloadingOverridingExample {
    public static void main(String[] args) {
        Vechicle vehicle = new Vechicle();
        Car car = new Car();
        
        System.out.println("=== Method Overloading Examples ===");
        vehicle.start();  // Calls Vechicle's start()
        vehicle.start("manual");  // Calls overloaded start(String mode)
        
        System.out.println("\n=== Method Overriding Examples ===");
        car.start();  // Calls overridden start() in Car
        car.start("automatic");  // Calls inherited overloaded start(String mode) from Vechicle
        car.start("automatic", 60);  // Calls overloaded start(String mode, int speed) in Car
    }
}
