package leetcode;

public class jumpGame {
    public static void main(String[] args) {
        int nums[]={2,3,1,1,4};

        int n=nums.length;
        int m=n-1;

        if(nums.length==1){
            System.out.println("true");
            return;
        }
        int maxReach = 0;

        if(nums.length > 0){

            for(int i=0;i<n;i++){

                if(i > maxReach) {
                    System.out.println("false");
                    return;
                }
                if(i+(nums[i])>=m){
                    System.out.println("true");
                    return;
                }
                maxReach = Math.max(maxReach, i + nums[i]);
            }

        }
        System.out.println("false");
    }
}
