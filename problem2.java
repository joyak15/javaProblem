import java.util.*;

public class problem2 {
    public static int minOperations(int[] A, int K) {
        int n = A.length;

        int remainder = A[0] % K;
        for (int num : A) {
            if (num % K != remainder) {
                return -1; // Not possible
            }
        }
        // Sort array
        Arrays.sort(A);

        int median = A[n / 2];

        int operations = 0;
        for (int num : A) {
            operations += Math.abs(num - median) / K;
        }

        return operations;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] A = new int[N];

        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        int K = sc.nextInt();

        System.out.println(minOperations(A, K));
        sc.close();
    }
}