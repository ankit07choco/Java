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