interface  Vehicle {
    void changerGear(int a );
    void speedUp(int a);
    void applyBrakes(int a);

} 

class Bicyle implements Vehicle {
    int speed;
    int gear;

    @Override
    public void changerGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
        System.out.println("Speed increased to: " + speed);
    }

    @Override
    public void applyBrakes(int decrement) {
        speed = speed - decrement;
        System.out.println("Speed decreased to: " + speed);
    }

    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}

class Car implements Vehicle {
    int speed;
    int gear;

    @Override
    public void changerGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
        System.out.println(" Car Speed increased to: " + speed);
    }

    @Override
    public void applyBrakes(int decrement) {
        speed = speed - decrement;
        System.out.println(" Car Speed decreased to: " + speed);
    }

    public void printStates() {
        System.out.println(" Car speed: " + speed + " gear: " + gear);
    }
}


public class act2 {
    public static void main(String[] args) {
        System.out.println("This is act2 class");
        Bicyle obj1 = new Bicyle();  
        obj1.changerGear(2);
        obj1.speedUp(3);
        obj1.applyBrakes(1);
        obj1.printStates();
        //  car class object
        Car obj2 = new Car();
        obj2.changerGear(3);
        obj2.speedUp(4);  
        obj2.applyBrakes(2);
        obj2.printStates();   
    }
}
