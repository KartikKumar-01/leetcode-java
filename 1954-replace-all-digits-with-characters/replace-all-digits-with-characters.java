class Solution {
    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i += 2) {
            char letter = s.charAt(i);
            result.append(letter);
            if (i + 1 < s.length()) {
                char digit = s.charAt(i + 1);
                char shifted = (char) (letter + (digit - '0'));
                result.append(shifted);
            }
        }
        return result.toString();
    }
}