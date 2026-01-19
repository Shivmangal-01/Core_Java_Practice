package Static;

public class CanWeOverloadStaticMethod {
    //yes , we can overload static method but we cannot override it that calls method hiding if we are creating
    // same static method in child also
    static void m1(){
        System.out.println("Static method without parameter");
    }
    static  void m1(int a){
        System.out.println("Static method with parameter int : "+a);
    }

    public static void main(String[] args) {
        CanWeOverloadStaticMethod.m1();
        CanWeOverloadStaticMethod.m1(100);
    }
}
