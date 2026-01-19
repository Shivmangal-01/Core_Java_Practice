package InheritanceTask;
class HybridGrandParent{
    void m1(){
        System.out.println("Grand Parent method");
    }
}
class HybridParent extends HybridGrandParent{
    void m2(){
        System.out.println("HybridPArent method");
    }
}
class Hybrid extends HybridParent{
    void m3(){
        System.out.println("Hybrid method");
    }
}
class HybridChild3 extends Hybrid{
    void m4(){
        System.out.println("Hybrid child3 method");
    }
}
class HybridChil4 extends Hybrid{
    void m5(){
        System.out.println("Hybrid Child4 method");
    }
}
public class Hybrid2 {
    public static void main(String[] args) {
        HybridChil4 obj=new HybridChil4();
        obj.m1();
        obj.m2();
        obj.m3();
        obj.m5();
        //obj.m4();//Cannot resolve method 'm4' in 'HybridChil4'
    }
}
