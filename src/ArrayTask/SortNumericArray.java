package ArrayTask;

public class SortNumericArray {
    public static void main(String[] args) {
        int []array={38,67,94,90,12};

        for(int i=0;i<array.length;i++){
            for (int j=0;j<array.length-i-1;j++){
                if(array[j]>array[j+1]){
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        for(int k:array){
            System.out.print(k+" ");
        }


    }
}
