//#Solid rectangle
import java.util.*;
class solid_rectangle{

    public static void main(String[] args) {
        int n=4;
        int m=5;

        for(int i=1;i<=n;i++){
            for(int j =1;j<=m;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}



//Hollow rectangle

class hollow_rectangle{

    public static void main(String[] args) {
        int n=4;
        int m=5;
        for (int i=1;i<=n;i++){
            for (int j=1;j<=m;j++){
                if(i==1||j==1||i==n||j==m){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }System.out.println();
        }
    }
}


//Half Pyramid

class half_pyr {

    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <=n ; i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }System.out.println();
        }
    }
}

//reverse half pyramid
class reverse_half_pyr{

    public static void main(String[] args) {
        int n = 5;
        for (int i = n; i >=1 ; i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }System.out.println();
        }
    }
}


//Inverted half pyramid(180 degree rotated)
class inverted_half_pyr {

        public static void main(String[] args) {
            int n=5;
            for ( int i = 1;i<=n;i++){
                for (int j = 1 ; j<=n-i;j++){
                    System.out.print(" ");
                }
                for ( int j =1;j<=i;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
}

//Half triangle with numbers

class half_triangle_with_num{

    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <=n ; i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }System.out.println();
        }
    }
}


//Inverted haf triangle with num

class inverted_triangle_with_num {

    public static void main(String[] args) {
        int n =5;
        for(int i =1;i<=n;i++){
            for(int j =1 ;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

//Floyd's triangle

class floyd{
    public static void main(String[] args) {
        int n=5;
        int num=1;
        for(int i = 1 ;i<=n;i++){
            for(int j =1 ;j<=i;j++){
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }
}
class zero_one{
    public static void main(String[] args) {
        int n=5;
        for (int i =1;i<=n;i++){
            for (int j=1;j<=i;j++){
                if((i+j) %2 ==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
}