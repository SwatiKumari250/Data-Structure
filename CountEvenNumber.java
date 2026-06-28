public class CountEvenNumber {

    public static int countEven(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 6, 8};
        System.out.println("Even count: " + countEven(arr));
    }
}
