//call by value
public class fun29 {
    public static void swap(int a,int b){// yaha pr a and b ki copy value aati hai na ki a and b ki value assign hoti hai

        int temp=a;
        a=b;
        b=temp;
        //System.out.println("the value of a is: "+a); yaha pr a ki value 2 aur b ki vlaue 10 print hogi kyuki ye function block mei likha hua hai
        //System.out.println("the value of b is: "+b);
    }
    public static void main(String[] args){
        int a=10;
        int b=2;
        swap(a,b);
        //System.out.println("the value of a is: "+a); yaha par a ki value 10 print hogi kyuki ye main function ke ander likha hua hai
                                                      
        //System.out.println("the value of b is: "+b); same for b also

    }
    
}
