class Animal{
    void disp(){
        System.out.println("This is parent class Animal");
    }
}
class Tiger extends Animal{

}
class Lion extends Animal{

}
class Snake extends Animal{

}
class Inheritance4{
    public static void main(String[] args){
        Lion l = new Lion();
        l.disp();
    }
}