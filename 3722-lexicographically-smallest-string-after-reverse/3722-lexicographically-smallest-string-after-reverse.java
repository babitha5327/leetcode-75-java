class Solution {
    public String lexSmallest(String s) {
        String ans = s;
        int n = s.length();
        for (int k = 1; k <= n; k++) {
            // Reverse first k characters
            String first = new StringBuilder(s.substring(0, k))
                           .reverse().toString() + s.substring(k);

            // Reverse last k characters
            String last = s.substring(0, n-k) +
                          new StringBuilder(s.substring(n-k))
                          .reverse().toString();

            if (first.compareTo(ans) < 0)
                ans = first;

            if (last.compareTo(ans) < 0)
                ans = last;
        }

        return ans;
    }
}