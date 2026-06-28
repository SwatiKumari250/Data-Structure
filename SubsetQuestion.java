import java.util.HashMap;

public class SubsetQuestion {

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {2, 3};

        SubsetQuestion obj = new SubsetQuestion();
        System.out.println(obj.isSubset(a, b));
    }

    public boolean isSubset(int a[], int b[]) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : a) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : b) {
            if (!map.containsKey(num) || map.get(num) == 0) {
                return false;
            }
            map.put(num, map.get(num) - 1);
        }

        return true;
    }
}
