package ArrayTask;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int arr[]={1,1,2,3,3,4,4,8};
        int arr2[]=new int[arr.length];
        int rd=0;
        for(int i=0;i<arr.length;i++){
            if(arr2[rd]!=arr[i]){
                rd++;

                arr2[rd]=arr[i];
            }
        }
        for(int j:arr2){
            System.out.print(j+" ");
        }



    }
}
