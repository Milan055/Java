//constructor overloading
class Student2{
    private String name;
    private int age;
    public Student2(){
        name="Sachchidanand Chaudhary";
        age=23;
    }
    public Student2(String name){
        this.name=name;
        age=23;
    }
    public Student2(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void disp(){
        System.out.println(name);
        System.out.println(age);
    }
    
}
public class Consturct1 {
    public static void main(String[] args){
        Student2 st1= new Student2();
        Student2 st2 = new Student2("Sachchidanand Chaudhary");
        Student2 st3 = new Student2("Sachchidanand Chaudhary",23);
        st1.disp();
        st2.disp();
        st3.disp();
    }
    
}
