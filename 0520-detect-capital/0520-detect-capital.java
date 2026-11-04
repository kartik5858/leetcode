class Solution {
    public boolean detectCapitalUse(String word) {
        String s = word;
        s = s.toLowerCase();
        if(s.equals(word))
            return true;
        s = s.toUpperCase();
        if(s.equals(word))
            return true;
        String h = String.valueOf(s.charAt(0));
        String p = s.substring(1, s.length());
        h = h.toUpperCase();
        p = p.toLowerCase();
        String res = h+p;
        if(res.equals(word))
            return true;

        return false;

    }
}