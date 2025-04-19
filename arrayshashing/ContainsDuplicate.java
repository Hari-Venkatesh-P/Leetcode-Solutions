package neetcode.arrayshashing;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> list = new HashSet<Integer>();
        for (int i = 0; i < nums.length; i++) {
            if(list.contains(nums[i])) return true;
            list.add(nums[i]);
        }
        return false;
    }
    
    public static void main(String[] args) {
        int[] l = {1,2,3,4};
        System.out.println(containsDuplicate(l));
        
    }
}
