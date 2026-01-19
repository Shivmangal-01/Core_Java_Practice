package InheritanceTask;
class AAA{
    void printPattern(int n){
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
class BBB extends AAA{
    void m2(){
        System.out.println("Child class method");
    }
}
public class SingleInheritance9 {
    public static void main(String[] args) {
        BBB b=new BBB();
        b.m2();
        b.printPattern(5);
    }
}
