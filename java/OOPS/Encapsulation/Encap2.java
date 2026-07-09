class Student{
    private int age;
    private String name;
    public void setData1(int a){
        age=a;
    }
    public void setData2(String b){
        name=b;
    }
    public void show(){
        System.out.println(name+" "+age);
    }

}
public class Encap2 {
    public static void main(String[] args){
        Student obj =new Student();
        Student obj1 = new Student();
        obj.setData1(33);
        obj1.setData1(23);
        obj.setData2("milan");
        obj.show();
        obj1.show();

    }
    
}
