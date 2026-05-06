import java.util.*;

public class problem1 {

    public static int maxCyclicSubstringSum(String s) {
        int n = s.length();
        String t = s + s;  // duplicate for circular handling

        Set<Character> set = new HashSet<>();
        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for (int right = 0; right < t.length(); right++) {
            char ch = t.charAt(right);
            int val = ch - 'a' + 1;

            // shrink window if duplicate OR size exceeds n
            while (set.contains(ch) || (right - left + 1) > n) {
                char leftChar = t.charAt(left);
                int leftVal = leftChar - 'a' + 1;

                set.remove(leftChar);
                sum -= leftVal;
                left++;
            }

            set.add(ch);
            sum += val;

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        String s = "abca";
        System.out.println(maxCyclicSubstringSum(s)); // Output: 6
    }
}
