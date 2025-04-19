package neetcode.arrayshashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hm = new HashMap<>();
        for (String string : strs) {
            char[] chArray  = string.toCharArray();
            Arrays.sort(chArray);
            String sortedString = String.valueOf(chArray);
            List<String> values = hm.getOrDefault(sortedString, new ArrayList<>());
            values.add(string);
            hm.put(sortedString, values);
        }
        return new ArrayList<>(hm.values());
    }   

    public static void main(String[] args) {
        String[] strs = { "eat","tea","tan","ate","nat","bat" };
        groupAnagrams(strs);
    }
}
