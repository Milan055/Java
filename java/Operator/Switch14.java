import java.util.*;
public class Switch14 {
    public static void main(String[] args){
        System.out.println("Press 1 for mango juice");
        System.out.println("Press 2 for oange juice");
        System.out.println("Press 3 for apple juice");
        System.out.println("preass 0 for exit");
        Scanner sc = new Scanner(System.in);
        System.out.println("Please choose the option = " );
        int value = sc.nextInt();
        switch(value){
            case 1:System.out.println(" you opted for mango juice");
                break;
            case 2:System.out.println(" you opted for orange juice");
                break;
            case 3:System.out.println("you opted for apple juice");
                break;
            case 0:System.out.println("you opted for nothing");
                break;
            default:System.out.println("wapas cahala ja ");
        }

    }
    
}
