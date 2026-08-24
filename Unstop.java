import java.util.Scanner;
class chessboard {
    public static String determineColor(String s) {
        char file = s.charAt(0);
        int rank = s.charAt(1) - '0';
        
        // Convert column char ('a'-'h') to a 1-indexed integer ('a' -> 1, 'b' -> 2, etc.)
        int fileIndex = file - 'a' + 1;
        
        // If the sum of file index and rank is even, it's Black; otherwise, it's White.
        if ((fileIndex + rank) % 2 == 0) {
            return "Black";
        } else {
            return "White";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim();
        String result = determineColor(s);
        System.out.println(result);
        scanner.close();
    }
}
//test