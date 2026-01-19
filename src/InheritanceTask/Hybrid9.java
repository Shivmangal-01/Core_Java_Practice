package InheritanceTask;
class Hybrid9GrandParent{
    void array(int []arr){
        for(int x:arr){
            System.out.println(x);
        }
    }
}
class Hybrid9Parent extends Hybrid9GrandParent{
    void arraySum(int[]arr){
        int sum=0;
        for (int x:arr){
            sum+=x;
        }
        System.out.println("Sum of array elements : "+sum);
    }
}
class Hybrid9Child1 extends Hybrid9Parent{
    void m1(){
        System.out.println("Child-1 method");
    }
}
class Hybrid9Child2 extends Hybrid9Parent{

}
public class Hybrid9 {
    public static void main(String[] args) {
        Hybrid9Child1 obj=new Hybrid9Child1();
        int arr[]={1,2,3,4,5};
        obj.array(arr);
        obj.arraySum(arr);
        obj.m1();

        Hybrid9Child2 obj2=new Hybrid9Child2();
        int arr2[]={10,20,30};
        obj2.array(arr2);
        obj2.arraySum(arr2);

    }
}
