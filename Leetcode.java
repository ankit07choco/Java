import java.util.*;
//27.remove element
class remove_element_array{
    public int removeElement(int[] nums,int val) {
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        remove_element_array s = new remove_element_array();
        int k = s.removeElement(nums, val);

        System.out.println("New length: " + k);
        for (int i = 0; i < k; i++) System.out.print(nums[i] + " ");
    }
}
//1365. How Many Numbers Are Smaller Than the Current Number
class num_less_than_curr_num {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] result=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j =0;j<nums.length;j++){
                if(nums[j]<nums[i]){
                    count++;
                }
            }
            result[i]=count;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read array size
        int n = sc.nextInt();
        int[] nums = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // Call function
        num_less_than_curr_num sol = new num_less_than_curr_num();
        int[] result = sol.smallerNumbersThanCurrent(nums);

        // Print result
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
//two sum
class two_sum {
    public int[] twoSum(int[] nums, int target) {
        int n =nums.length;

        for(int i=0;i<n;i++){
            for(int j =i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}
//70. Climbing Stairs
class climbing_stairs {
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }
        int prev=1;
        int prev1=2;
        for(int i=3;i<=n;i++){
            int current=prev1+prev;
            prev=prev1;
            prev1=current;
        }
        return prev1;
    }
}
//509. Fibonacci Number
class Fibonacci {
    public int fib(int n) {
        if(n<=1){
            return n;
        }
        int prev0 =0;
        int current=0;
        int prev1=1;
        for(int i=2;i<=n;i++){
            current=prev0+prev1;
            prev0=prev1;
            prev1=current;

        }
        return current;
    }
}
//Integer Palindrome check
class Int_Palindrome {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        String str=String.valueOf(x);
        String reversed=new StringBuilder(str).reverse().toString();

        return str.equals(reversed);
    }
}
//125.valid Palindrome
class Solution {
    public boolean isPalindrome(String s) {
        /*String a=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        String reversed=new StringBuilder(a).reverse().toString();
        return a.equals(reversed);
        */
        int i=0;
        int j=s.length()-1;
        while(i<j){
            while(i<j && !Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }
            while(i<j && !Character.isLetterOrDigit(s.charAt(j))){
                j--;
            }
            if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}