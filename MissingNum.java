import java.util.Scanner;

public class MissingNum {

    static int findMissingNum(int[] arr) {
        int n = arr.length + 1;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n - 1];
            for (int i = 0; i < n - 1; i++) {
                arr[i] = sc.nextInt();
            }

            int missingNum = findMissingNum(arr);
            System.out.println(missingNum);
        }

        sc.close();
    }
}

