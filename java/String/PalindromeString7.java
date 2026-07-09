import java.util.*;
public class PalindromeString7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        String revstr = "
        ";
        for(int i=str.length()-1;i>=0;i--){
             revstr = revstr+str.charAt(i);

        }
        System.out.println(revstr.toLowerCase());
        if(revstr.toLowerCase().equals(str.toLowerCase())){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
         
    }
    
}
