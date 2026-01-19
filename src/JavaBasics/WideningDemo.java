package JavaBasics;

public class WideningDemo {
    public static void main(String[] args) {
        byte b=10;
        short c=b;
        System.out.println("Byte :"+b);
        System.out.println("Short :"+c);

        int i=c;
        int i1=b;
        System.out.println("Int i:" +i);
        System.out.println("Int i1 :"+i1);

        int val=23456789;
        long l=val;
        System.out.println("Int val : "+val);
        System.out.println("Long val : "+l);

        float f=l;
        System.out.println("Float : "+f);


        double d=val;
        System.out.println("double : "+d);


    }
}
