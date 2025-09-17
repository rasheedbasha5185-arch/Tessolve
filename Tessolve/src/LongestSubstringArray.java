public class LongestSubstringArray {
    public static String longestSubstring(String s) {
        int[] lastIndex = new int[256]; // stores last index of characters
        for (int i = 0; i < 256; i++) {
            lastIndex[i] = -1; // initialize all to -1
        }

        int start = 0;       // start index of current substring
        int maxLen = 0;      // max length found
        int bestStart = 0;   // starting index of longest substring

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (lastIndex[c] >= start) {
                start = lastIndex[c] + 1; // move start if character repeated
            }

            lastIndex[c] = right; // update last seen index

            if (right - start + 1 > maxLen) {
                maxLen = right - start + 1;
                bestStart = start;
            }
        }

        return s.substring(bestStart, bestStart + maxLen);
    }

    public static void main(String[] args) {
        String str = "rashre";
        System.out.println("Longest substring without repeating characters: "
                + longestSubstring(str));
    }
}
