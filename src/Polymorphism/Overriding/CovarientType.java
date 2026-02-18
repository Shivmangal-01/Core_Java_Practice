package Polymorphism.Overriding;
class CovarientTypeParent{
    Number sum(int a,int b){
        return a+b;
    }
}
public class CovarientType extends CovarientTypeParent {
    @Override
    Integer sum(int a,int b) {
        return a+b+100;
    }

    public static void main(String[] args) {
        CovarientType obj=new CovarientType();
        System.out.println(obj.sum(1,2));
    }
}
