class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder("");

        int i = 0, j = 1;
        while (i < s.length()) {
            res.append(s.charAt(i));

            if (j < s.length()) {
                res.append(shift(s.charAt(i), s.charAt(j)));
            }

            i += 2;
            j += 2;
        }

        return res.toString();
    }

    public char shift(char s, char d) {
        return (char) (s + (d - '0'));
    }
}