package neetcode.stack;

import java.util.Stack;

public class AsteriodCollision {

    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (Integer asteriod : asteroids) {
            if (stack.isEmpty()) {
                stack.push(asteriod);
            } else {
                boolean curAsteroidBlast = false;
                while (!curAsteroidBlast && !stack.isEmpty() && (stack.peek() > 0 && asteriod < 0)) {
                    if (Math.abs(stack.peek()) == Math.abs(asteriod)) {
                        stack.pop();
                        curAsteroidBlast = true;
                    } else if (!stack.isEmpty() && Math.abs(stack.peek()) > Math.abs(asteriod)) {
                        curAsteroidBlast = true;
                    } else if (!stack.isEmpty() && Math.abs(stack.peek()) < Math.abs(asteriod)) {
                        stack.pop();
                    }
                }
                if (!curAsteroidBlast) {
                    stack.push(asteriod);
                }
            }
        }
        return stack.stream().mapToInt(a -> a).toArray();
    }

    public static void main(String[] args) {
        // System.out.println(asteroidCollision(new int[] {5,10,-5 }));
        // System.out.println(asteroidCollision(new int[] {8,-8 }));
        // System.out.println(asteroidCollision(new int[] {10,2,-5 }));
        System.out.println(asteroidCollision(new int[] { -2, -1, 1, 2 }));

    }
}
