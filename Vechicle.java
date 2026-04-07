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
