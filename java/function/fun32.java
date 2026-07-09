public class fun32 {
    public static int factorial(int n){
        int f=1;
        for (int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    
    public static int BinCoefficient(int n ,int r){
        int N= factorial(n);
        int R= factorial(r);
        int NmR=factorial(n-r);
        int bincof=N/(R*NmR);
        return bincof;
        

    }
    public static void main(String[] args){
    //int a=6;
    //int b=3;
    //int c=BinCoefficient(a,b);
        System.out.println("The binomial coefficient is"+BinCoefficient(6, 3));
    }
    
}
