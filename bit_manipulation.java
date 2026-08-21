import java.util.Scanner;

class get_bit {
    public static void main(String[] args) {
        int n =5;
        int pos=2;
        int bitMask=1<<pos;
        if((bitMask & n)==0){
            System.out.println("bit was zero");
        }
        else{
            System.out.println("bit was one");
        }
    }
}
class set_bit{
    public static void main(String[] args) {
        int n=5;
        int pos=1;
        int bitMask=1<<pos;

        int newNumber=bitMask | n;
        System.out.println(newNumber);
    }
}
class clear_bit{
    public static void main(String[] args) {
        int n =5;
        int pos=2;
        int bitMask=1<<pos;
        int notbitMask=~(bitMask);

        int newNumber= notbitMask & n;
        System.out.println(newNumber);
    }
}
class update_bit{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println("Enter which bit have to update");
        int pos=sc.nextInt();
        System.out.println("Which operation have to perform (0 or 1)");
        int oper=sc.nextInt();

        if(oper==1){
            int bitMask=1<<pos;
            int newNumber=bitMask | n;
            System.out.println(newNumber);

        }
        else{
            int bitMask=1<<pos;
            int newNumber=bitMask & n;
            System.out.println(newNumber);
        }
        sc.close();
    }
}