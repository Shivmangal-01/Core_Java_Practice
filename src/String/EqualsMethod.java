package String;

public class EqualsMethod {
    public static void main(String[] args) {
        String s1="java";
        String s2="java";
        System.out.println(s1==s2);//true
        System.out.println(s1.equals(s2));//true(content is also same)
        String s3=new String("Programming");
        String s4=new String("Java Programming");
        System.out.println(s3==s4);//it checks content then its returning false
        System.out.println(s3==s4);//false -it checks memory address using new every time new object creates in heap
        String s5=new String();//creates empty string object
        System.out.println(s5.length());//if length=0 then this string is empty
    }
}
