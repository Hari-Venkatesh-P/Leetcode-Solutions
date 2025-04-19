package neetcode.binarysearch;

public class CapacityToShip {

    public static int shippingDays(int [] weights, int curCapacity) {
        int sum = 0;
        int days = 1;
        for (int weight : weights) {
            if(sum + weight <= curCapacity) {
                sum = sum + weight;
            } else {
                sum = weight;
                days++;
            }
        }
        return days;
    }

    public static int shipWithinDays(int[] weights, int days) {
        int rightBound = 0;
        int leftBound = 0;
        int result = Integer.MAX_VALUE;
        for (int i : weights) {
            leftBound = Math.max(i, leftBound);
            rightBound = Math.addExact(rightBound, i);
        }
        while (leftBound <= rightBound) {
            int curCapacity = leftBound + ((rightBound - leftBound) / 2);
            int curShippingDays = shippingDays(weights, curCapacity);
            if(curShippingDays <= days) {
                result = Math.min(curCapacity, result);
            }
            if(curShippingDays > days) {
                leftBound = curCapacity + 1;
            } else {
                rightBound = curCapacity - 1;;
            }
        }

        // BRUTE FORCE
        // for (int i = leftBound; i <= rightBound; i++) {
        //     int curShippingDays = shippingDays(weights, i);
        //     if(curShippingDays <= days) {
        //         result = Math.min(i, result);
        //     }
        // }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(shipWithinDays(new int[] { 1,2,3, 3 }, 3));
        System.out.println(shipWithinDays(new int[] { 1,2,3,1,1 }, 4));


        System.out.println(shipWithinDays(new int[] { 1,2,3,4,5,6,7,8,9,10 }, 5));
        System.out.println(shipWithinDays(new int[] { 3,2,2,4,1,4 }, 3));

    }
}
