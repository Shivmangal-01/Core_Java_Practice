package InheritanceTask;
class HybridGrandParent2{
    HybridGrandParent2(){
        System.out.println("Constructor of Hybrid GrandPArent");
    }
}
class HybridParent1 extends HybridGrandParent2{
    HybridParent1(){
        System.out.println("Constructor of Hybrid parent");
    }
}
class HybridChild4 extends HybridParent1{

}
class HybridChild5 extends HybridParent1{

}
public class Hybrid3 {
    public static void main(String[] args) {
        HybridChild4 obj=new HybridChild4();
        HybridChild5 obj2=new HybridChild5();
    }
}
