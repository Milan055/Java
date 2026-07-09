interface  car {
    void drive(); 
}
/*class Wagnor implements car{
    public void drive(){
        System.out.println("Driving");
    }  
    }
*/
public class AnonimousInnerClass {
    public static void main(String[] args){
        car obj = new car(){
            public void drive(){
                System.out.println("Driving");
            }
        };
        obj.drive();
    }
    
}
