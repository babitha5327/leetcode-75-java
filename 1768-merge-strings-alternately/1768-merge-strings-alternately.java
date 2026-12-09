class Solution {
    public String mergeAlternately(String w1, String w2) {
        StringBuilder sb= new StringBuilder();
        int max_length=Math.max(w1.length(),w2.length());
        for(int i=0;i<max_length;i++){

    if (i < w1.length()) {
        sb.append(w1.charAt(i));
    }

    if (i < w2.length()) {
        sb.append(w2.charAt(i));
        }    }
  return sb.toString();
    }
}