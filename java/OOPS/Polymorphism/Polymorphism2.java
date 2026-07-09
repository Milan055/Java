class Aeroplane{
    void takeoff(){
        System.out.println("Aeroplane take off");
    }
    void fly(){
        System.out.println("Aeroplane is flying");
    }
}
class Cargoplane extends Aeroplane{
    void takeoff(){
        System.out.println("Cargoplane take off");
    }
    void fly(){
        System.out.println("Cargoplane fly at low height");
    }
}
class Passengerplane extends Aeroplane{
    void fly(){
        System.out.println("Passengerpane is flying");
    }
    void takeoff(){
        System.out.println("Passenger plane takeoff");
    }
}
class AirPort{
    void poly(Aeroplane ref){
        ref.takeoff();
    ref.fly();
    System.out.println("-------------------------------------------");

    }
    
}
public class Polymorphism2{
    public static void main(String[] args){
        Cargoplane cp = new Cargoplane();
        Passengerplane pp = new Passengerplane();
        AirPort ap = new AirPort();
        ap.poly(cp);
        ap.poly(pp);
    }
}

