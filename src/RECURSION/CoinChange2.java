package RECURSION;

public class CoinChange2 {
    public static int solve(int amount,int coin[],int index){
        if(amount==0){
            return 1;
        }

        if(amount < 0|| index >= coin.length){
            return 0;
        }

        int include = solve(amount-coin[index],coin,index);
        int exclude = solve(amount,coin,index+1);
        int finalans=include + exclude;
        return finalans;

    }

    public static void main(String[] args) {
        int amount = 5;
        int coin[]={1,2,5};
        int index=0;
        int ans = solve(amount,coin,index);
        System.out.println(ans);
    }
}
