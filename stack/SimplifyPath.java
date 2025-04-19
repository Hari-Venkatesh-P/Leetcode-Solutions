package neetcode.stack;

import java.util.Stack;

public class SimplifyPath {

    public static String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] tokens = path.split("/");
        for (String token : tokens) {
            if(token.length() > 0 && !token.equals(".")) {
                if(token.equals("..") && !stack.empty()) {
                    stack.pop();
                } else if(!token.equals("..")) {
                    stack.push(token);
                }
            }
        }
        return "/" + String.join("/", stack);
    }

    public static void main(String[] args) {
        // System.out.println(simplifyPath("/home/"));
        // System.out.println(simplifyPath("/home//foo/"));
        // System.out.println(simplifyPath("/..()./a/../b/c/../d/./"));
        System.out.println(simplifyPath("/home/user/Documents/../Pictures"));
    }
}
