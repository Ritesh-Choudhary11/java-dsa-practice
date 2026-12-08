package RECURSION;

public class Triangle_Problem {
    public static int solve(int triangle[][],int col , int row){
        if(row == triangle.length-1){
            return triangle[row][col];
        }
        int DownAns=solve(triangle,col,row+1);
        int DiagonalAns=solve(triangle,col+1,row+1);

        int finalans = triangle[row][col] + Math.min(DownAns, DiagonalAns);
        return finalans;
    }

    public static void main(String[] args) {
        int triangle[][]={{2},{3,4},{6,5,7},{4,1,8,3}};
        int col=0;
        int row=0;
        int ans = solve(triangle,col,row);
        System.out.println(ans);
    }
}
