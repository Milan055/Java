//final vs immuatability
public class String6 {
    public static void main(String[] args){
        /*final int a = 10;
        int a=20;          // it will give compile time error we can not change the value after final
        System.out.println(a);*/
         /* 
        final String str1 = new String("Milan");
        str1=str1.concat("Chaudhary");    this will also give cmplie tile erroe as we can not change refrence
        System.out.println(str1);          adress after final keyword and this is immutable string too                                         
        */
        final StringBuffer str =new StringBuffer("Milan");
        str.append(" Chaudhary");
        System.out.println(str);
    }
}