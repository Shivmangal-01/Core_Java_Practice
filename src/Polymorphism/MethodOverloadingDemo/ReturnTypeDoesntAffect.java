package Polymorphism.MethodOverloadingDemo;

public class ReturnTypeDoesntAffect {
    void show(){
        System.out.println("Void show");
    }
    int show(int a){
        return a;
    }
    String show(String s){
        return s;
    }
    public static void main(String[] args) {
        ReturnTypeDoesntAffect obj=new ReturnTypeDoesntAffect();
        System.out.println(obj.show(100));
        System.out.println(obj.show("Java"));
        obj.show();
    }
}
