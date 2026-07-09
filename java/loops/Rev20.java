public class Rev20{
    public static void main(String[] args){
        int n=123456;
        int r=n;
        while(n>0){
        
            int last_digit=n%10;
            System.out.print(last_digit+" ");
            n=n/10;


        }
        System.out.println();
        System.out.println(r);
    }
}