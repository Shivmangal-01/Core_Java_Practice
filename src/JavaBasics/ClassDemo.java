package JavaBasics;

public class ClassDemo {
    void m1(){
        System.out.println("Method without parameters and void return type");
    }
    void m2(String msg){
        System.out.println("Method with void return type and String parameter ");
        System.out.println("String : "+msg);
    }
    int m3(){
        System.out.println("Return int value but method without parameter");
        return 10;
    }
    double m4(int a,String s){
        return 10;
    }

    public static void main(String[] args) {
        //Object of a class
        ClassDemo obj=new ClassDemo();
        //method calling using object
        obj.m1();
        obj.m2("Hey");
        obj.m3();
        //obj.m4("hello",10); //C.E
        obj.m4(10,"XYZ");
    }
}
