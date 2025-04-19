package neetcode.binarysearch;

public class KokoEating {

    public static int getEatingHours(int[] piles, int currSpeed) {
        int hours = 0;
        for (int p : piles) {
            hours += Math.ceil((double) p / currSpeed);
        }
        return hours;
    }

    public static int minEatingSpeed(int[] piles, int h) {
        int leftBound = 1;
        int rightBound = 0;
        
        for (int pile : piles) {
            rightBound = Math.max(pile, rightBound);
        }

        int result = Integer.MAX_VALUE;
 
        while (leftBound <= rightBound) {
            int currSpeed = leftBound + ((rightBound - leftBound) / 2);
            int currentHours = getEatingHours(piles, currSpeed);
            if (currentHours <= h) {
                result = Math.min(result, currSpeed);
            }
            if(currentHours > h) {
                leftBound = currSpeed + 1;
            } else {
                rightBound = currSpeed - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // System.out.println(minEatingSpeed(new int[] { 3, 6, 7, 11 }, 8));
        // System.out.println(minEatingSpeed(new int[] { 30,11,23,4,20}, 5));
        // System.out.println(minEatingSpeed(new int[] { 30,11,23,4,20}, 6));
        // System.out.println(minEatingSpeed(new int[] { 312884470 }, 312884469));
        System.out.println(minEatingSpeed(new int[] { 332484035,524908576,855865114,632922376,222257295,690155293,112677673,679580077,337406589,290818316,877337160,901728858,679284947,688210097,692137887,718203285,629455728,941802184 }, 823855818));

    }
}
