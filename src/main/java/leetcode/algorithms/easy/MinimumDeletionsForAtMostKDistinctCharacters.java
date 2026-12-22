package leetcode.algorithms.easy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 3545. Minimum Deletions for At Most K Distinct Characters
public class MinimumDeletionsForAtMostKDistinctCharacters {

    public int minDeletion(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        counts.sort(Collections.reverseOrder());

        int res = 0;
        for(int i = k; i < counts.size(); i++) {
            res += counts.get(i);
        }
        return res;
    }
}
