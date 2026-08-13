import java.util.*;

//Enter 3 numbers from the user & make a function to print their average.

class average_of_3_nums {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number a:");
        double a=sc.nextDouble();
        System.out.println("Enter number b:");
        double b=sc.nextDouble();
        System.out.println("Enter number c:");
        double c=sc.nextDouble();
        double average_of_3_nums=(a+b+c)/3.0;
        System.out.println(average_of_3_nums);
        sc.close();
    }

}

//Write a function to print the sum of all odd numbers from 1 to n.
class sum_of_n_numbers{
    public static void main(String[] args){
        System.out.println("Enter the number till have to sum:");
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int num=0;
        for(int i=1;i<=n;i++){
            num=num+i;//num+=i

        }
        System.out.println(num);
        sc.close();

    }

}
//Write a function which takes in 2 numbers and returns the greater of those two.
 class greater{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a input");
        int a =sc.nextInt();
        System.out.println("Enter another input");
        int b=sc.nextInt();
        if(a> b){
            System.out.println(a+" is greater than "+b);
        }
        else if (a==b) {
            System.out.println(a+" is equals to "+b);
            
        } 
        else if(b>a){
            System.out.println(b+" is greater than "+a);

        }
        else {
            System.out.println("Wrong inputs");
        }
        sc.close();
    }
 }
 //Write a function that takes in the radius as input and returns the circumference of a circle.
 class circumference_of_circle{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the radius value:");
        double radius=sc.nextDouble();
        double circumference=2*3.14*radius;
        System.out.println(circumference);
        sc.close();
    }
 }
//Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.
class vote{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the age in years only");
        int a=sc.nextInt();
        if(a>=18){
            System.out.println("Eligible");
        }else{
            System.out.println("Not eligible");
        }
        sc.close();
    }
}
//Infinite loop in do-while
class infinite{
    public static void main(String[] args){
        do{
            System.out.println("I love Java");
        }while(true);

    }
}
//Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 
class NumberCounter{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int positives=0;
        int negatives=0;
        int zeros=0;
        char choice;
        do{
            System.out.print("Enter a number");
            double num=sc.nextDouble();

            if(num>0){
                positives++;
            }
            else if(num<0){
                negatives++;

            }
            else{
                zeros++;
            }
            System.out.println("Do you want to continue.  (y/n)");
            choice=sc.next().toLowerCase().charAt(0);
        }while (choice=='y') ;
            
        System.out.println("\n----Summary----");
        System.out.println("Postivie Numbers:"+positives);
        System.out.println("Negative Numbers:"+negatives);
        System.out.println("Zeros:"+zeros);
        sc.close();
    }
}
//Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
class power{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the base number");
        double x=sc.nextDouble();
        System.out.println("Enter the exponent");
        double n=sc.nextDouble();
        System.out.println(Math.pow(x,n));
        sc.close();
    }
}
//Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
class GCD{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        while(b!=0){
            int temp =b;
            b=a%b;
            a=temp;

        }
        System.out.println("GCD="+a);
        sc.close();

    }
}
/*Write a program to print Fibonacci series of n terms where n is input by user :
0 1 1 2 3 5 8 13 21 ..... 
In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
(BONUS)
 */

class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
        sc.close();
    }
}
//Factorial

class Factorial{
    public static void printFactorial(int n){
        if(n<0){
            System.out.println("Invalid input");
            return;
        }
        int Factorial=1;
        for(int i=1;i<=n;i++){
            Factorial=Factorial*i;
        }
        System.out.println(Factorial);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n =sc.nextInt();
        System.out.println("The factorial is:");

        printFactorial(n);
        sc.close();
    }
}