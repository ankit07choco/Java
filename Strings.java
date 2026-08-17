import java.util.Scanner;


/**
Reverse the Strings
 */
class Strings_reverse {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuilder a=new StringBuilder(sc.nextLine());
        for(int i=0;i<a.length()/2;i++){
            int front=i;
            int back=a.length()-1-i;

            char frontChar=a.charAt(front);
            char backChar=a.charAt(back);

            a.setCharAt(front,backChar);
            a.setCharAt(back, frontChar);
        }
        System.out.println(a);
        sc.close();
    }

    
}