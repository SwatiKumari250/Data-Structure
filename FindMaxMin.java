public class FindMaxMin{ 

    static void findminmax(int[] arr) {

        int max = arr[0];

        //first traversal for maximum
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        } 

        int min = arr[0];

        //second traversal for minimum
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Maximum element is: " + max);
        System.out.println("Minimum element is: " + min);
    } 

    public static void main(String[] args) {

        int arr[] = {8, 3, 10, 5, 1, 6};

        findminmax(arr);
    }
    
}
