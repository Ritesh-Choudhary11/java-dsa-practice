package RECURSION;
import java.util.ArrayList;
import java.util.List;


public class CombinationSum {

    public static void solve(int candidates[],int target,int index,List<List<Integer>> ans,List<Integer> output){
        if(target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        if(index >= candidates.length){
            return;
        }
        if(target < 0){
            return;
        }
        int currvalue = candidates[index];
        output.add(currvalue);

        //include step
        solve(candidates,target-candidates[index],index,ans,output);

        //backtarcking step
        output.remove(output.size()-1);

        //exclude step
        solve(candidates,target,index+1,ans,output);


    }

    public static void main(String[] args) {
        int target=7;
        int candidates[]={2,3,6,7};
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> output = new ArrayList<>();

        int index = 0;


        solve(candidates,target,index,ans,output);
        System.out.println(ans);

    }
}
