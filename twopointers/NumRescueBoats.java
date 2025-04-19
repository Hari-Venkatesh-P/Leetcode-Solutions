package neetcode.twopointers;

import java.util.Arrays;

public class NumRescueBoats {
    public static int numRescueBoats(int[] people, int limit) {
        int boats = 0;
        Arrays.sort(people);
        int left = 0;
        int right = people.length - 1;
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                left++;
                right--;
                boats++;
            } else if (people[right] <= limit) {
                right--;
                boats++;
            } else if (people[left] <= limit) {
                left++;
                boats++;
            } 
        }
        return boats;
    }

    public static void main(String[] args) {
        // System.out.println(numRescueBoats(new int[] { 1,2 }, 3));
        System.out.println(numRescueBoats(new int[] { 3,5,3,4}, 5));
    }
}
