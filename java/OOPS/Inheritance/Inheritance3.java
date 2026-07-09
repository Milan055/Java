class Standard9{
    int percent;
    void disp1(){
        percent=98;
        System.out.println("I got "+percent+"% in class 9");
    }
}
class Standard10 extends Standard9{
    int percent;
    void disp2(){
        percent=92;
        System.out.println("I got "+percent+"% in class 10");
    }
}
class Standard12 extends Standard10{
    int percent;
    void disp3(){
        percent=96;
        System.out.println("I got "+percent+"% in class 12");
    }
}
public class Inheritance3 {
    public static void main(String[] args){
        Standard12 st =new Standard12();
        st.disp2();
    }
    
}
