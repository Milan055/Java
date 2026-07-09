import java.util.*;
public class palindrone{
    public static void main(String[] args){
        System.out.println("enter the Number: ");
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();
        int r=num;
        int last=0;
        while(num>0){
            last=num%10;
            System.out.print(last);
            num=num/10; 
        }
        System.out.println(r);
        if(r==last){
        System.out.println("Palindrome");
        }
        else{
        System.out.println("not palindrome");
        }

    }
}