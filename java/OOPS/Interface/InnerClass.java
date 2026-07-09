class A{
    public void show(){
        System.out.println("In show");
    }
    class B{
        public void Disp(){
            System.out.println("In disp");
        }
    }
}
public class InnerClass {
    public static void main(String[] args){
        A obj = new A();
        A.B obj1= obj.new B();
        obj.show();
        obj1.Disp();
    }
    
}
