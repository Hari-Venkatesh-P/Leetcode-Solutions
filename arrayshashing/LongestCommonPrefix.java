package neetcode.arrayshashing;

public class LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        String result = strs[0];
        for (int i = 1; i < strs.length; i++) {
            String curString = strs[i];
            int counter = 0;
            while(counter < curString.length() && counter < result.length()) {
                if(curString.charAt(counter) != result.charAt(counter)) {
                    break;
                }
                counter++;
            }
            result = result.substring(0, counter);
            if(result.length() == 0) {
                break;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower","flow","flight"}));
    }
}
