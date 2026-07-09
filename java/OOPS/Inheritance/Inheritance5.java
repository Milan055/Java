class Aeroplane{
    public void Takeoff(){
        System.out.println("Aeroplane is taking off");
    }
    public void Fly(){
        System.out.println("Aeroplane is flying");
    }
}
class CargoPlane extends Aeroplane{
    public void Fly(){
        System.out.println("Cargoplane fly at low height");
    }
    public void Carry(){
        System.out.println("Cargo planes carry goods");
    }
}
class PassengerAeroplane extends Aeroplane{
    public void Fly(){
        System.out.println("Passenger plane Fly at medium height");
    }
    public void Carry(){
        System.out.println("Passenger plane carry passenger");
    }
}
public class Inheritance5 {
    public static void main(String[] args){
        PassengerAeroplane PA = new PassengerAeroplane();
        CargoPlane CA = new CargoPlane();
        PA.Carry();
        PA.Fly();
        PA.Takeoff();
        CA.Carry();
        CA.Fly();
        CA.Takeoff();
    }
    
}
