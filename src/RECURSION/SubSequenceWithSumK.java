package RECURSION;

public class SubSequenceWithSumK {
    public static boolean solve(int arr[],int index,int k,int sum){
        if(index>=arr.length){
            if(sum==k){
                return true;
            }
            else{
                return false;
            }
        }


        boolean include=solve(arr,index+1,k,sum+arr[index]);
        boolean exclude= solve(arr,index+1,k,sum);
        boolean ans= include || exclude;
        return ans;
    }

    public static void main(String[] args) {
        int sum=0;
        int index=0;
        int arr[]={2,3,5,7,9};
        int k=26;
        boolean finalans=solve(arr,index,k,sum);
        System.out.println(finalans);
    }
}
