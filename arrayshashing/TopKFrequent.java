package neetcode.arrayshashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TopKFrequent {

    public static int getKeyAndPop(int value, Map<Integer, Integer> map) {
        for (Map.Entry<Integer, Integer> element : map.entrySet()) {
            if(element.getValue() == value) {
                map.remove(element.getKey());
                return element.getKey();
            }
        }
        return 0;
    }

    public static int[] topKFrequent(int[] nums, int k) {
        if(nums.length == k) return nums;
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        for (int i : nums) {
            map.put(i, Optional.ofNullable(map.get(i)).orElse(0) + 1);
        }
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list, Collections.reverseOrder());
        for (int i = 0; i < k; i++) {
            result[i] = getKeyAndPop(list.get(i), map);
        }
        return result;
    }


    

    public static void main(String[] args) {
        // topKFrequent(new int[]{1}, 1);
        // topKFrequent(new int[]{1,1,1,1,2,2,2,3}, 2);
        // topKFrequent(new int[]{1,2}, 2);
        topKFrequent(new int[]{4,1,-1,2,-1,2,3}, 2);
    }
}
