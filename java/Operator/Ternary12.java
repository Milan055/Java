import java.util.*;
public class Ternary12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks");
        int marks= sc.nextInt();
        String type=marks>=33?"pass":"Fail";
        System.out.println(type);
    }
}
