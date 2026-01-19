package InheritanceTask;
class Parent2{

    double avg(int []arr){
        int sum=0;
        for(int res:arr){
            sum +=res;
        }
        return(double) sum/ arr.length;

    }
}
class Child2 extends Parent2{
    int count(int []arr){
        int count=0;
        for(int i:arr){
            count++;
        }
        return count;
    }

}
public class SingleInheritance4 {
    public static void main(String[] args) {
        Child2 obj=new Child2();
        int arr[]={10,20,30,40,50};
        System.out.println("Count of an array elements : "+obj.count(arr));
        System.out.println("Average of array : "+obj.avg(arr));

    }
}
