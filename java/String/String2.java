public class String2 {
    public static void main(String[] args){
        String s1="Milan";
        String s2="Milan";
        String s3=new String("Milan");
        String s4 =new String("Milan");
        System.out.println(s2==s1);//it comparing memeory refrence so its result is true because both refereing to same 
        System.out.println(s3==s4); // it will give flase because refrence is diffrenet 
        System.out.println(s1.equals(s4));//it will give true because  it comoaring contets of s1 and s4
        System.out.println(s3.equals(s1));// it will also give true
    }
    
}
