package InheritanceTask;
class AA{
    int sub(int a,int b){
        return a-b;
    }
}
class BB extends AA{
    void m1(){
        System.out.println("Child class method");
    }
}
public class SingleInheritance8 {
    public static void main(String[] args) {
        BB b=new BB();
        b.m1();
        System.out.println(b.sub(10,5));
    }
}
