package RECURSION;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class candidates_2 {

    public static void solve(int candidates[],int target,int index,List<List<Integer>> ans, List<Integer> output){
        if(target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        if(target<0){
            return;
        }
        if(index >= candidates.length){
            return;
        }

        int currvalue = candidates[index];
        output.add(currvalue);

        solve(candidates,target-candidates[index],index+1,ans,output);

        output.remove(output.size()-1);

        while(index+1 < candidates.length && candidates[index]==candidates[index+1]){
            index++;
        }

        solve(candidates,target,index+1,ans,output);
    }

    public static void main(String[] args) {
        int target=8;
        int candidates[]={10,1,2,7,6,1,5};

        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index = 0;
        solve(candidates,target,index,ans,output);
        System.out.println(ans);
    }
}
