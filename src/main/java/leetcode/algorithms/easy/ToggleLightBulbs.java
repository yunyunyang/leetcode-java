package leetcode.algorithms.easy;

import java.util.ArrayList;
import java.util.List;

// 3842. Toggle Light Bulbs
public class ToggleLightBulbs {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        int[] ary = new int[101];
        for (int bulb : bulbs) {
            ary[bulb] += 1;
        }

        for (int i = 0; i < ary.length; i++) {
            if (ary[i] % 2 != 0) {
                res.add(i);
            }
        }

        return res;
    }
}
