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
public class Polymorphism1{
    public static void main(String[] args){
        Cargoplane cp = new Cargoplane();
        Passengerplane pp = new Passengerplane();
        Aeroplane ref;
        ref=cp;
        ref.fly();
        ref.takeoff();
        System.out.println("==========================================");
        ref=pp;
        ref.fly();
        ref.takeoff();
    }
}     

