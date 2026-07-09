import java.util.*;
public class fun28 {
    public static int Sum(int num1,int num2){
       int sum=num1+num2;
       return sum;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the vale of first number: ");
        int a= sc.nextInt();
        System.out.println("Enter the vale of Second number: ");
        int b= sc.nextInt();
    
        int sum =Sum(a,b);
        System.out.println("The sum is: " +sum);
    }
    
}
    

