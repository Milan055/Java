public class fun31 {
    public static int Factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    public static void main(String[] args){
        int a=6;
        int result=Factorial(a);
        System.out.println("the factorial is: "+result);
    }
}
