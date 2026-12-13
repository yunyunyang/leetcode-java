package leetcode.algorithms.easy;

// 1844. Replace All Digits with Characters
public class ReplaceAllDigitsWithCharacters {

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < s.length(); i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}
