package RECURSION;

public class HouseRobber {
    public static int solve(int index,int nums[]){
        if(index >= nums.length){
            return 0;
        }
        int include = nums[index] + solve(index+2, nums);
        int exclude = 0 + solve(index+1, nums);
        int finalAns= Math.max(include,exclude);
        return finalAns;
    }
    public static void main(String[] args) {
        int nums []= {1,2,3,1};
        int index = 0;
        int ans = solve(index,nums);
        System.out.println(ans);

    }
}
