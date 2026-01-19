package JavaBasics;

public class NarrowingTest {
    public static void main(String[] args) {
        double d=1234567.90;
        long l=(long)d;
        System.out.println("Long : "+l);//1234567  (decimal points loss)


        long val=2234567895l;
        int i=(int)val;
        //2,147,483,647   int MAX Value
        System.out.println("Int : "+i);//data loss


        int ch=97;
        char c=(char)ch;
        System.out.println("Char : "+c); //a

        //byte b=c; //C.E incompatible type
        byte b=(byte)c;
        System.out.println("Byte : "+b); //97

        short s=1278;
        byte sb=(byte)s;
        System.out.println("Byte :"+sb);


    }
}
