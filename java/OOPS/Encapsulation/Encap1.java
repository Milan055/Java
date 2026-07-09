/*
class Student{
    int age;
    String name;
    public void show(){
        System.out.println(name+" "+age);
    }
}
public class Encap1{
    public static void main(String[] args){
        Student obj = new Student();        // yha pr obc reference banaye hain Stuednt ko refere krne ke liye kyuki vo heap mei hain
        obj.name="Sachchcidanand";          // yha pr hum bahar ki duiya se data access kr pa rhe hain but encapsulation mei ye nhi hona chahiye
        obj.age=23;                        // bahar ki duniya mtlb dusri class se data access kr rhe
        obj.show();                        // ye show function mei jo hai vo result deta hai krta hai


    }
}
*/
class Student{
    private int age;
    private String name;
    public void setData(){
        age=23;
        name="Milan"; 
    }
    public void show(){
        System.out.println(name+" "+age);
    }

}
public class Encap1{
    public static void main(String[] args){
        Student obj = new Student();
        obj.setData();
        obj.show();
    }
}