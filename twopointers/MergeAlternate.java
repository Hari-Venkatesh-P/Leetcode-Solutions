package neetcode.twopointers;

public class MergeAlternate {

    public static String mergeAlternately(String word1, String word2) {
        StringBuffer sb = new StringBuffer();
        int word1P = 0;
        int word2P = 0;
        while (word1P < word1.length() && word2P < word2.length()) {
            sb.append(word1.charAt(word1P));
            sb.append(word2.charAt(word2P));
            word1P++;
            word2P++;
        }
        while (word1P < word1.length()) {
            sb.append(word1.charAt(word1P));
            word1P++;
        }
        while (word2P < word2.length()) {
            sb.append(word2.charAt(word2P));
            word2P++;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(mergeAlternately("abc", "pqr"));
        System.out.println(mergeAlternately("ab", "pqrs"));
        System.out.println(mergeAlternately("abcd", "pq"));
    }
}
