package InheritanceTask;
class AB{
    void printStarTriangle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
class XY extends AB{
    void printReverseTriangle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
public class SingleInheritance10 {
    public static void main(String[] args) {
        XY obj=new XY();
        obj.printReverseTriangle(5);
        obj.printStarTriangle(5);
    }
}
