public class WaveSortQuestion { 
    void sortInWave(int arr[]) {

        int n = arr.length;

        //swap adjacent elements
        for (int i = 0; i < n -1; i += 2) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
    }
     
    public static void main(String[] args) {
        WaveSortQuestion waveSort = new WaveSortQuestion();

        int arr[] = {1, 2, 3, 4, 5};
        waveSort.sortInWave(arr);
        for (int i : arr) {
            System.out.println(i + " ");
        }
    }
}
