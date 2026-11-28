package RECURSION;

public class Basics2 {

    static int  count(int arr[],int i,int count){
        if(i>=arr.length){
            return count;
        }
        count++;
        return count(arr,i+1,count);
    }

    static void search(int arr[],int target,int i){
        if(i>=arr.length){
            return;
        }

        if(arr[i]==target){
            System.out.println(i);
        }
        search(arr,target,i+1);

    }


    static void FindMax(int arr[],int i,int maxi){
        if(i>=arr.length){
            System.out.println(maxi);
            return;
        }

        if(maxi<arr[i]){
            maxi=arr[i];

        }
        FindMax(arr,i+1,maxi);


    }

    static void printArray(int arr[],int n){

        if(n==0){
            return;
        }
        System.out.println(arr[n-1]);
        printArray(arr,n-1);

    }

    public static void print1_N(int n,int count){
        if(count>n){
            return;
        }
        System.out.println(count);
        count++;
        print1_N(n,count);
    }

    public static void printN_1(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printN_1(n-1);
    }

    public static void  name(int n){
        if(n==0){
            return;
        }
        System.out.println("Ritesh");
        name(n-1);

    }
    public static void main(String[] args) {
        //name(10);
        //printN_1(10);
        //print1_N(10,1);
        int arr[]={2,3,4,5,6};
        //int n=arr.length;
       // printArray(arr,n);
        int i=0;
        //int target=5;
        //int maxi=Integer.MIN_VALUE;
        //FindMax(arr,i,maxi);
        //search(arr,target,i);
        int count =0;
        int ans =count(arr,i,count);
        System.out.println(ans);



    }
}
