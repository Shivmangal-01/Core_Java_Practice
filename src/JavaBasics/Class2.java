package JavaBasics;

public class Class2 {
    void meth1(){
        System.out.println("This method returns nothing");
    }
    void meth2(String msg){
        System.out.println("Method with String parameters : "+msg);
    }
    long meth3(int a,long b){
        return a*b;
    }
    int meth4(){
        System.out.println("Return int value but without parameters.");
        return 100;
    }

    public static void main(String[] args) {
        //object
        Class2 obj=new Class2();
        obj.meth1();
        obj.meth2("Hey");
        long res=obj.meth3(10,20);
        System.out.println("Multiplication : "+ res);
        int val=obj.meth4();
        System.out.println(val);
    }
}
