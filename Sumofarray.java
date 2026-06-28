public class Sumofarray {

    // Method to calculate sum of array elements
    public static int sumOfArray(int[] arr) {
        int sum = 0;
        
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    // Main method to test
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Sum of array: " + sumOfArray(numbers));
    }
}

