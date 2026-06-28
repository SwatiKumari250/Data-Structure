/**
 * Array Traversal Patterns - Complete Guide
 * 
 * These patterns help solve array problems efficiently by visiting elements
 * in specific orders for different use cases.
 */

public class ArrayTraversalPatterns {

    // ============================================================
    // 1. LINEAR TRAVERSAL (Left to Right)
    // ============================================================
    /**
     * Simple left-to-right traversal
     * Use case: Find max, min, sum, count, search
     * Time: O(n), Space: O(1)
     */
    public static void linearTraversal(int[] arr) {
        System.out.println("\n1. LINEAR TRAVERSAL (Left to Right):");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // ============================================================
    // 2. REVERSE TRAVERSAL (Right to Left)
    // ============================================================
    /**
     * Right-to-left traversal
     * Use case: Reverse array, find last occurrence, reverse printing
     * Time: O(n), Space: O(1)
     */
    public static void reverseTraversal(int[] arr) {
        System.out.println("\n2. REVERSE TRAVERSAL (Right to Left):");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // ============================================================
    // 3. TWO POINTER TRAVERSAL
    // ============================================================
    /**
     * Pointers from both ends moving towards center
     * Use case: Find pair sum, palindrome check, reverse array, merge sorted
     * Time: O(n), Space: O(1)
     */
    public static void twoPointerTraversal(int[] arr) {
        System.out.println("\n3. TWO POINTER TRAVERSAL:");
        int left = 0, right = arr.length - 1;
        while (left < right) {
            System.out.print("(" + arr[left] + "," + arr[right] + ") ");
            left++;
            right--;
        }
        System.out.println();
    }

    // Example: Find if pair exists with target sum
    public static boolean findPairWithSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    // ============================================================
    // 4. SLIDING WINDOW TRAVERSAL
    // ============================================================
    /**
     * Fixed or variable size window moving across array
     * Use case: Max sum subarray, min window substring, longest subarray
     * Time: O(n), Space: O(k) - k is window size
     */
    public static int maxSumSubarray(int[] arr, int k) {
        System.out.println("\n4. SLIDING WINDOW TRAVERSAL:");
        if (arr.length < k) return -1;

        // Calculate first window
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += arr[i];
        }
        int maxSum = currentSum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {
            currentSum = currentSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Max sum of " + k + " consecutive elements: " + maxSum);
        return maxSum;
    }

    // ============================================================
    // 5. FAST AND SLOW POINTER (Tortoise and Hare)
    // ============================================================
    /**
     * Two pointers at different speeds
     * Use case: Middle element, cycle detection, remove duplicates
     * Time: O(n), Space: O(1)
     */
    public static int findMiddleElement(int[] arr) {
        System.out.println("\n5. FAST AND SLOW POINTER:");
        int slow = 0, fast = 0;
        while (fast < arr.length && fast + 1 < arr.length) {
            slow++;
            fast += 2;
        }
        System.out.println("Middle element at index " + slow + ": " + arr[slow]);
        return arr[slow];
    }

    // ============================================================
    // 6. PREFIX SUM TRAVERSAL
    // ============================================================
    /**
     * Build array of cumulative sums
     * Use case: Range sum queries, subarray operations
     * Time: O(n) build + O(1) query, Space: O(n)
     */
    public static int[] buildPrefixSum(int[] arr) {
        System.out.println("\n6. PREFIX SUM TRAVERSAL:");
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.print("Original: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.print("\nPrefix:   ");
        for (int x : prefix) System.out.print(x + " ");
        System.out.println();
        return prefix;
    }

    // ============================================================
    // 7. SUFFIX SUM TRAVERSAL
    // ============================================================
    /**
     * Build array of reverse cumulative sums
     * Use case: Right side operations, rearrange by sign
     * Time: O(n) build + O(1) query, Space: O(n)
     */
    public static int[] buildSuffixSum(int[] arr) {
        System.out.println("\n7. SUFFIX SUM TRAVERSAL:");
        int[] suffix = new int[arr.length];
        suffix[arr.length - 1] = arr[arr.length - 1];

        for (int i = arr.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        System.out.print("Original: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.print("\nSuffix:   ");
        for (int x : suffix) System.out.print(x + " ");
        System.out.println();
        return suffix;
    }

    // ============================================================
    // 8. ZIGZAG TRAVERSAL
    // ============================================================
    /**
     * Traverse diagonally in 2D array
     * Use case: 2D matrix traversals
     */
    public static void zigzagTraversal(int[][] matrix) {
        System.out.println("\n8. ZIGZAG TRAVERSAL (2D):");
        int m = matrix.length;
        int n = matrix[0].length;

        for (int sum = 0; sum < m + n - 1; sum++) {
            if (sum % 2 == 0) {
                // Go bottom-left
                int i = Math.min(sum, m - 1);
                int j = sum - i;
                while (i >= 0 && j < n) {
                    System.out.print(matrix[i][j] + " ");
                    i--;
                    j++;
                }
            } else {
                // Go top-right
                int j = Math.min(sum, n - 1);
                int i = sum - j;
                while (j >= 0 && i < m) {
                    System.out.print(matrix[i][j] + " ");
                    i++;
                    j--;
                }
            }
        }
        System.out.println();
    }

    // ============================================================
    // 9. SPIRAL TRAVERSAL
    // ============================================================
    /**
     * Traverse matrix in spiral order
     * Use case: Spiral matrix traversal and generation
     */
    public static void spiralTraversal(int[][] matrix) {
        System.out.println("\n9. SPIRAL TRAVERSAL:");
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // Traverse right
            for (int i = left; i <= right; i++) {
                System.out.print(matrix[top][i] + " ");
            }
            top++;

            // Traverse down
            for (int i = top; i <= bottom; i++) {
                System.out.print(matrix[i][right] + " ");
            }
            right--;

            // Traverse left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(matrix[bottom][i] + " ");
                }
                bottom--;
            }

            // Traverse up
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(matrix[i][left] + " ");
                }
                left++;
            }
        }
        System.out.println();
    }

    // ============================================================
    // 10. SKIP PATTERN TRAVERSAL
    // ============================================================
    /**
     * Skip elements based on pattern
     * Use case: Even indices, odd indices, multiples, etc.
     */
    public static void skipPatternTraversal(int[] arr, int step) {
        System.out.println("\n10. SKIP PATTERN TRAVERSAL (step=" + step + "):");
        for (int i = 0; i < arr.length; i += step) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // ============================================================
    // 11. PARTITION TRAVERSAL (Two Pass)
    // ============================================================
    /**
     * First collect one type, then another
     * Use case: Rearrange by sign, move zeros to end
     */
    public static void rearrangeBySign(int[] arr) {
        System.out.println("\n11. PARTITION TRAVERSAL:");
        int[] positive = new int[arr.length];
        int[] negative = new int[arr.length];
        int posIdx = 0, negIdx = 0;

        // First pass: separate positive and negative
        for (int x : arr) {
            if (x >= 0) {
                positive[posIdx++] = x;
            } else {
                negative[negIdx++] = x;
            }
        }

        // Second pass: merge back
        int idx = 0;
        for (int i = 0; i < posIdx; i++) {
            arr[idx++] = positive[i];
        }
        for (int i = 0; i < negIdx; i++) {
            arr[idx++] = negative[i];
        }

        System.out.print("Result: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    // ============================================================
    // 12. INPLACE SWAP TRAVERSAL
    // ============================================================
    /**
     * Swap elements in-place while traversing
     * Use case: Reverse array, rearrange elements
     */
    public static void reverseInplace(int[] arr) {
        System.out.println("\n12. INPLACE SWAP TRAVERSAL:");
        for (int i = 0; i < arr.length / 2; i++) {
            // Swap
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        System.out.print("Reversed: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    // ============================================================
    // DEMO
    // ============================================================
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] arr2 = {-5, 3, -2, 8, -1, 4};

        System.out.println("========== ARRAY TRAVERSAL PATTERNS ==========");

        // 1D Array Patterns
        linearTraversal(arr);
        reverseTraversal(arr);
        twoPointerTraversal(arr);

        System.out.println("\n--- Two Pointer Example ---");
        System.out.println("Pair with sum 10 exists: " + findPairWithSum(arr, 10));

        maxSumSubarray(arr, 3);

        findMiddleElement(arr);

        buildPrefixSum(arr);

        buildSuffixSum(arr);

        skipPatternTraversal(arr, 2);

        rearrangeBySign(arr2);

        int[] arrCopy = arr.clone();
        reverseInplace(arrCopy);

        // 2D Array Patterns
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        zigzagTraversal(matrix);
        spiralTraversal(matrix);
    }
}
