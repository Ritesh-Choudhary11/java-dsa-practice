package RECURSION;

public class partation_equal_subset {

    public static boolean solve(int arr[],int index,int target){

        if(target==0){
            return true;
        }

        if(target<0){
            return false;
        }

        if(index>= arr.length){
            return false;
        }


        boolean include = solve(arr,index+1,target-arr[index]);
        boolean exclude = solve(arr,index+1,target);

        return include || exclude;

    }

    public static void main(String[] args) {
        int arr[]={1,5,11,5};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }

        if((sum&1)==1){
            System.out.println(false);
            return;
        }
        int target = sum/2;
        int index=0;
        boolean ans= solve(arr,index,target);
        System.out.println(ans);
    }
}
