class Student1{
    private int age;
    private String name;
    public void setData1(int age){
        this.age=age;
    }
    public void setData2(String name){
        this.name=name;
    }
    public void show(){
        System.out.println(name+" "+age);
    }
}
public class Encap3 {
    public static void main(String[] args){
        Student1 obj1 =  new Student1();
        Student1 obj2 = new Student1();
        obj1.setData1(23);
        obj1.setData2("milan");
        obj2.setData1(26);
        obj2.setData2("Rohan");
        obj1.show();
        obj2.show();
    }
    
}
