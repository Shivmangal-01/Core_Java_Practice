package InheritanceTask;
class GrandParent2{
    void iteratingThroughArray(int[]arr){
        for (int x:arr){
            System.out.print(x+" ");
            System.out.println();
        }
    }
}
class Parent7 extends GrandParent2{
    void ArrayElementPresentOrNot(int arr[],int element){
        int x=0;
        for(int i:arr){
            if(i==element){
                x=1;
            }
        }
        if(x==1){
            System.out.println("Element present in array");
        }
        else {
            System.out.println("Element not present in array");
        }
    }
}
class Child7 extends Parent7{

}
public class MultilevelInheritance7 {
    public static void main(String[] args) {
       Child7 obj=new Child7();
       int []arr={1,2,3,4,5};
       obj.iteratingThroughArray(arr);
       obj.ArrayElementPresentOrNot(arr,3);
    }
}
