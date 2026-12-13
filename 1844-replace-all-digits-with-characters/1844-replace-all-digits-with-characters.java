
class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for (int i = 1; i < s.length(); i += 2) {

            char prev = s.charAt(i - 1);
            int shift = s.charAt(i) - '0';

            char newChar = (char)(prev + shift);

            sb.setCharAt(i, newChar);
        }

        return sb.toString();
    }
}
