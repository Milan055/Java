//special string methods
public class String3{
    public static void main(String[] args){
        String str ="Sachchidanand Chaudhary   ";
        System.out.println(str);
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.length());
        System.out.println(str.charAt(1));
        System.out.println(str.substring(12));
        System.out.println(str.substring(0,13));
        System.out.println(str.indexOf("c"));
        System.out.println(str.lastIndexOf("c"));
        System.out.println(str.trim());//its removes the space in the begin and at the end

    }
}
