package Polymorphism;

public class MethodOverloading {
    int add(int a,int b){
        return  a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    int add(int a,int b,int c){
        return  a+b+c;
    }

    public static void main(String[] args) {
        MethodOverloading obj=new MethodOverloading();
        System.out.println(obj.add(10,20));//30
        System.out.println(obj.add(10.0,20.5));//30.5
        System.out.println(obj.add(1,2,3));//6

    }
}
