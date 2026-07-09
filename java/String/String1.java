public class String1{
    public static void main(String[] args){
        String s1="My name is milan";
        String s2= new String("My name is milan");
        StringBuilder s3 = new StringBuilder("My name is milan");
        s1.concat("Chaudhary");
        s2.concat("Chaudhary");
        s3.append("   Chaudhary");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}