package ArrayTask;

public class MoveArrayElementUsingAnotherArray {
    public static void main(String[] args) {
        int []arr1={10,20,30}; //op-{30,10,20};
        int []arr2=new int[arr1.length];
        for(int i=0;i< arr1.length-1;i++){
            arr2[i+1]=arr1[i];
        }
        arr2[0]=arr1[arr1.length-1];
        for (int k:arr2){
            System.out.print(k+" ");
        }
    }
}
