package InheritanceTask;
class Parent3{
    int length(int[]arr){
        int len=0;
        for(int i:arr){
            len++;
        }
        return len;
    }
}
class Child3 extends Parent3{

}
public class SingleInheritance5 {
    public static void main(String[] args) {
        Child3 obj=new Child3();
        int arr[]={1,2,3,4,5,6,7};
        System.out.println(" Length of an array : "+obj.length(arr));
    }
}

