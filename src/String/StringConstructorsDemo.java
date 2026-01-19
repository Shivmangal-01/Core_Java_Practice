package String;

public class StringConstructorsDemo {
    public static void main(String[] args) {
        String s1="hey";   //1
        String s2=new String();  //2 (empty string)
        String s3=new String("Hello");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        StringBuffer sb=new StringBuffer("Java");
        StringBuilder sb2=new StringBuilder("Programms");
        System.out.println(sb);
        System.out.println(sb2);

        //byte array to string
        byte []b={101,102,103};
        String s4=new String(b);
        System.out.println(s4);

        //char array to string
        char[] c=new char[]{'a','b','c'};
        //String s5=new String(c);
        System.out.println(c);  //it prints c object
        //System.out.println(s5); //it returns string


    }
}
