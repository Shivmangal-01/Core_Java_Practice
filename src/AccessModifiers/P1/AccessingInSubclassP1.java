package AccessModifiers.P1;

public class AccessingInSubclassP1 extends AccessModifiersDemo {
    public static void main(String[] args) {
        AccessModifiersDemo obj=new AccessModifiersDemo();
        obj.m2();
        obj.m3();
        obj.m4();
        //only private method cannot access becuase private methods can only accessible within in the class only
    }
}
