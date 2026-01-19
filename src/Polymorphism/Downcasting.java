package Polymorphism;
class DowncastParent{
    void show(){
        System.out.println("PArent");
    }
}
class DowncastChild extends DowncastParent{
    @Override
    void show(){
        System.out.println("Child");
    }

    void m1(){
        System.out.println("Child add on method");
    }
}
public class Downcasting {
    public static void main(String[] args) {
        DowncastParent dp=new DowncastChild();
        dp.show(); //child

        //downcasting
//        DowncastChild dc=(DowncastChild) dp;
//        dc.show();
//        dc.m1();

        //downcast in safe way
//        if(dp instanceof DowncastChild){
//            DowncastChild dc=(DowncastChild) dp;//downcast
//            dc.m1();   //child specific method
//        }else {
//            System.out.println("Object is not of child type");
//        }
    }
}
