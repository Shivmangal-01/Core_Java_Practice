package AccessModifiers.P2;

import AccessModifiers.P1.AccessModifiersDemo;

public class AccessModifiersTest1  extends AccessModifiersDemo{
    public static void main(String[] args) {
        AccessModifiersDemo obj=new AccessModifiersDemo();
        obj.m2(); //public modifier is accessible everywhere
        //obj.m3();

    }
}
