interface Computer{
     void CompileCode();
}
class Laptop implements Computer{
    public void CompileCode(){
        System.out.println("You got 5 Errors");
    }
}
class Desktop implements Computer{
    public void CompileCode(){
        System.out.println("You got 5 Errors,Faster");
    }
}
class Developer{
       //2.Laptop obj = new Laptop();
    public void BuildApp(Computer obj){
        System.out.println("Building app");
       //1. Laptop obj = new Laptop();
        obj.CompileCode();
    }

}
public class Interface1{
    public static void main(String[] args){
        //Laptop obj = new Laptop();
        Desktop obj = new Desktop();
        Developer Dev = new Developer();
        Dev.BuildApp(obj);
        
    }
}