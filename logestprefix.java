package Array;
import java.util.Arrays;

public class logestprefix {
    public static String longestCommonPrefix(String[] strs) {
        // Initialize a StringBuilder to build the result
        StringBuilder result = new StringBuilder();

        // Edge case: if the array is empty, return ""
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Sort the array of strings lexicographically
        Arrays.sort(strs);

        // Get the first and last strings from the sorted array
        char[] first = strs[0].toCharArray();
        char[] last = strs[strs.length - 1].toCharArray();

        // Compare characters one by one
        for (int i = 0; i < first.length; i++) {
            if (i >= last.length || first[i] != last[i]) {
                break;
            }
            result.append(first[i]);
        }

        // Convert StringBuilder to String and return
        return result.toString();
    }

    // Main method to test the function
    public static void main(String[] args) {
        String[] input = {"flower", "flow", "flight"};
        String prefix = longestCommonPrefix(input);
        System.out.println("Longest Common Prefix: " + prefix); // Output: "fl"
    }
}

