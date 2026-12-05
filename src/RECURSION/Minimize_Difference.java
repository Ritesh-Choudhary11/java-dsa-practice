package RECURSION;

public class Minimize_Difference {
    public static int solve(int target,int arr[][],int row,int sum){

        if(row>=arr.length){
            return Math.abs(target-sum);
        }
            int mini=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            int ans= solve(target,arr,row+1,sum+arr[row][i]);
            mini=Math.min(mini,ans);
        }
        return mini;


    }

    public static void main(String[] args) {
        int target=13;
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        int row=0;
        int sum=0;
       int ans = solve(target,arr,row,sum);
        System.out.println("ans is "+ans);
    }
}
