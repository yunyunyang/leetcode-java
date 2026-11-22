package leetcode.algorithms.easy;

// 2124. Check if All A's Appears Before All B's
public class CheckIfAllAsAppearsBeforeAllBs {

    public boolean checkString(String s) {
        char cur = 'a';
        for (char ch : s.toCharArray()) {
            if (ch == 'b')
                cur = 'b';

            if (cur == 'b' && ch == 'a')
                return false;
        }
        return true;
    }
}
