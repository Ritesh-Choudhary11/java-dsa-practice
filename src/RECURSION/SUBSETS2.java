package RECURSION;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class SUBSETS2 {

    public static void solve(int nums[],int index,List<Integer> output,List<List<Integer>> ans){
        // base case
        if(index>=nums.length){
            ans.add(new ArrayList<>(output));
            return;
        }
        int currvalue=nums[index];
        output.add(currvalue);
        //include step
        solve(nums,index+1,output,ans);
        //backtracking step
        output.remove(output.size()-1);

        while(index+1<nums.length && nums[index]==nums[index+1]){
            index++;
        }
        //exclude step
        solve(nums,index+1,output,ans);

    }

    public static void main(String[] args) {
        int nums[]={1,2,2};
        Arrays.sort(nums);
        List<List<Integer>> ans =new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index = 0;
        solve(nums,index,output,ans);
        System.out.println(ans);

    }
}
