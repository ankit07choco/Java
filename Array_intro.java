import java.util.Arrays;
import java.util.Scanner;

class search{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the length of list");
        int n=sc.nextInt();
        int numbers[]=new int[n];
        for(int i=0;i<n;i++){
            numbers[i]=sc.nextInt();
        }

        int x=sc.nextInt();

        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==x){
                System.out.println(x+" Found at index no.:"+i);
            }
            sc.close();
        }


    }
}
class twoDarray{
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        System.out.println("Input number of rows:");
        int rows=sc.nextInt();
        System.out.println("Input number of coloumns:");
        int cols=sc.nextInt();
        int [][] numbers=new int [rows][cols];
        for (int i=0;i<rows;i++){
            for (int j =0;j<cols;j++){
                numbers[i][j]=sc.nextInt();
            }
        }
        System.out.println("Input the number to find:");
        int x=sc.nextInt();

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(numbers[i][j]==x){
                    System.out.println(x+"found at index:"+i+" "+j+" ");
                }
            }sc.close();
        }
    }
}
//Compare the triplets
class triplets{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int arr=3;
        int a[]=new int[arr];
        int b[]=new int[arr];
        int Alice_score=0;
        int Bob_score=0;
        for(int i=0;i<arr;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<arr;i++){
            b[i]=sc.nextInt();
        }

        for(int i=0;i<arr;i++){
            if(a[i]>b[i]){
                Alice_score+=1;
            }
            else if (a[i]<b[i]) {
                Bob_score+=1;
                
            }
        }
        System.out.println(Alice_score+" "+Bob_score);
        sc.close();
    }
}

//A very big sum
class long_sum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr =new long[n];
        long sum =0;

        for(int i=0;i<n;i++){
            arr[i]=sc.nextLong();
        }
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }System.out.println(sum);
        sc.close();
    }
}
//Diagonal difference
class Diagonal_diff{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the array size nxn:");
        int n =sc.nextInt();
        int arr[][]=new int[n][n];

        for(int i=0;i<n;i++){
            for(int j =0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int primaryDiagonal=0;
        int secondaryDiagonal =0;

        for(int i=0;i<n;i++){
            primaryDiagonal+=arr[i][i];
            secondaryDiagonal=arr[i][n-1-i];
        }
        System.out.println(Math.abs(primaryDiagonal-secondaryDiagonal));
        sc.close();
    }
}
//Given an array of integers, calculate the ratios of its elements that are Positives, Negatives, and Zeros. Print the decimal value of each fraction on a new line with 6 places after the decimal.

class plusMinus{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n =sc.nextInt();
        int[] arr=new int[n];
        int Positives=0;
        int Negatives=0;
        int Zeros=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                Positives+=1;
            }
            else if(arr[i]<0){
                Negatives+=1;
            }
            else{
                Zeros+=1;
            }
        }
        int total=Positives+Negatives+Zeros;
        System.out.printf(".%6f%n",(double)Positives/total);
        System.out.printf(".%6f%n",(double)Negatives/total);
        System.out.printf(".%6f%n",(double)Zeros/total);
        sc.close();
    }
}
//

class minMaxSum{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        long MinSum=0;
        long MaxSum=0;
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i=0;i<n-1;i++){
            MinSum+=arr[i];
        }
        for(int i=1;i<n;i++){
            MaxSum+=arr[i];
        }
        System.out.println(MinSum+" "+MaxSum);
        sc.close();
    }
}