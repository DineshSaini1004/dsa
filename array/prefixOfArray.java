
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        String sp = "";

        while (i < words.length) {
            sp = sp + words[i];
            i++;

            if (sp.equals(s)) {
                return true;
            }

            if (sp.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
