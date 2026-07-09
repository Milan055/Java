class Demo1{
    int x;
    int y;
    Demo1(){
       
        System.out.println("This is non para constructor of Demo1");
    }
    Demo1(int a,int b){
        System.out.println("This is param counstructor of Demo1");
       // a=x;
        //b=y;
    }
}
class Demo2 extends Demo1{
    int m;
    int n;
    Demo2(){
        super(10,11);
        System.out.println("This is non parametr cons of class Demo2");
    }
    Demo2(int m,int n){
        System.out.println("This is para cons of class Demo2");
        //m=x;
        //n=y;
    }
}

public class Inheritance6 {
    public static void main(String[] args){
        Demo1 d1 = new Demo1();
        Demo2 d2 = new Demo2();
       // d1.Demo1();
    }
    
}
