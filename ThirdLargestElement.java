import java.util.Arrays;

class  ThirdLargestElement {
    static int thirdLargest(int[] arr) {
        int n = arr.length;

        if (n < 3) {
            return -1;
        } 

        Arrays.sort(arr); 

        return arr[n - 3];

    } 
    public static void main(String[] args) {

        int[] arr = { 2, 4, 1, 3, 5}; 

        System.out.println(thirdLargest(arr));
    }
}