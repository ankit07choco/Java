public class Recursion {
    public static void printNumb(int n) {
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        printNumb(n-1);

    }
    public static void main(String[] args) {
        int n=5;
        printNumb(n);
    }
}
//Write number 5 to 1
class FiveToOne{
    public static void printNumb(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printNumb(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        printNumb(n);
    }
}
class OnetoFive{
    public static void printNumb(int n) {
        if(n==6){
            return;
        }
        System.out.println(n);
        printNumb(n+1);
    }
    public static void main(String[] args) {
        int n=1;
        printNumb(n);
    }
}
class sum_of_n_num{
    public static void printSum(int i,int n,int sum) {
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum+=i;
        printSum(i+1, n, sum);
    }
    public static void main(String[] args) {
        printSum(0, 10, 0);
    }
}
class fact{
    public static int calcFactoril(int n) {
        if(n==1||n==0){
            return 1;
        }
        int fact_nm1=calcFactoril(n-1);
        int fact_n=n*fact_nm1;
        return fact_n;
    }
    public static void main(String[] args) {
        int n=10;
        int ans= calcFactoril(n);
        System.out.println(ans);
    }
}
class fib{
    public static void fibonacci(int a, int b,int n){
        if(n==0){
            return;
        }
        int c=a+b;
        System.out.println(c);
        fibonacci(b, c, n-1);

    }
    public static void main(String[] args) {
        int a=0,b=1;
        System.out.println(a);
        System.out.println(b);
        int n =7;
        fibonacci(a, b, n-2);
    }
}
class x_n{
    public static int calcPower(int x,int n) {
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        int xPownm1=calcPower(x,n-1);
        int xPown=x*xPownm1;
        return xPown;
        
    }
    public static void main(String[] args) {
        int x=2,n=5;
        int ans=calcPower(x, n);
        System.out.println(ans);;
    }
}