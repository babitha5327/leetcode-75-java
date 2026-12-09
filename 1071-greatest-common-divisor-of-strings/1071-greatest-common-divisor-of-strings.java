
class Solution {
    public String gcdOfStrings(String str1, String str2) {

        int min = Math.min(str1.length(), str2.length());

        for (int i = min; i >= 1; i--) {

            if (str1.length() % i == 0 && str2.length() % i == 0) {

                String sub = str1.substring(0, i);

                if (str1.equals(sub.repeat(str1.length() / i)) &&
                    str2.equals(sub.repeat(str2.length() / i))) {

                    return sub;
                }
            }
        }

        return "";
    }
}
