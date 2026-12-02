package RECURSION;

public class CoinChange1 {

    public static int solve(int amount,int coin[],int index){
        if(amount==0){
             return 0;
        }
        if(amount<0){
            return Integer.MAX_VALUE;
        }
        if(index>=coin.length){
            return Integer.MAX_VALUE;
        }

        int include=solve(amount-coin[index],coin,index);

        if(include != Integer.MAX_VALUE) {
            include = 1 + include;
        }
        
        int exclude=solve(amount,coin,index+1);
        int finalans=Math.min(include,exclude);
        return finalans;
    }
    public static void main(String[] args) {
        int coin[]={1,2,5};
        int amount=11;
        int index=0;
        int ans =solve(amount,coin,index);
        System.out.println(ans);

    }
}
