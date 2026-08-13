import java.util.Arrays;
public class lift_user {

    
    public static int maxPeople(int input1, int input2, int[] input3) {
        Arrays.sort(input3);
        
        int count = 0;
        int currentWeight = 0;
        
        for (int weight : input3) {
            if (currentWeight + weight <= input2) {
                currentWeight += weight;
                count++;
            } else {
                break;
            }
        }
        
        return count;
    }

    // Main method required for Java execution
    public static void main(String[] args) {
        int input1 = 3;
        int input2 = 9;
        int[] input3 = {5, 1, 5};

        int result = maxPeople(input1, input2, input3);
        System.out.println(result); // Outputs: 2
    }
}