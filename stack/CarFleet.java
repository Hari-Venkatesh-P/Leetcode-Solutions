package neetcode.stack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class CarFleet {

    public static int carFleet(int target, int[] position, int[] speed) {
        HashMap<Integer, Integer> speedMap = new HashMap<>();
        for (int i = 0; i < speed.length; i++) {
            speedMap.put(position[i], speed[i]);
        }
        Stack<Double> timeStack = new Stack<>();
        Arrays.sort(position);
        double time = 0.0;
        for (int i = position.length - 1; i >= 0; i--) {
            time = (double) (target - position[i]) / speedMap.getOrDefault(position[i], 0);
            if (timeStack.empty()) {
                timeStack.add(time);
            } else {
                double last = timeStack.peek();
                if (last < time) {
                    timeStack.add(time);
                }
            }
        }
        return timeStack.size();
    }

    public static void main(String[] args) {
        int target = 12;
        int[] position = { 10,8,0,5,3 };
        int[] speed = { 2,4,1,1,3 };
        System.out.println(carFleet(target, position, speed));
    }
}
