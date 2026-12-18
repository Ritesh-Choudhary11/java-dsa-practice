package RECURSION;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class candidates_3 {

    public static void solve(int index,int candidates[],List<List<Integer>> ans,List<Integer> output,int count,int k,int target){

        if(count > k){
            return;
        }

        if(count == k && target == 0){
            ans.add(new ArrayList<>(output));
            return;
        }

        if(index >= candidates.length){
            return;
        }

        if(target < 0){
            return;
        }
        int currvalue=candidates[index];
        output.add(currvalue);

        //include step
        solve(index+1,candidates,ans,output,count+1,k,target-candidates[index]);

        //backtarcking step
        output.remove(output.size()-1);

        while(index+1 < candidates.length && candidates[index]==candidates[index+1]){
            index++;
        }


        //exclude step
        solve(index+1,candidates,ans,output,count,k,target);

    }

    public static void main(String[] args) {
        int k=3;
        int n=7;
        int index = 0;
        int candidates[] = {1,2,3,4,5,6,7,8,9};
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int count =0;
        int target=n;
        solve(index,candidates,ans,output,count,k,target);
        System.out.println(ans);

    }
}
