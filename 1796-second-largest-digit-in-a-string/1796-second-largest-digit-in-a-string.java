class Solution {
    public int secondHighest(String s) {
int l = -1;
        int sl = -1;
 for (int i = 0; i < s.length(); i++) {
   char ch = s.charAt(i);
       if (Character.isDigit(ch)) {

                int num = ch - '0';
          if (num > l) {
                    sl = l;
                    l = num;
                }
                else if (num < l && num > sl) {
                    sl = num;
                }
            }
        }
return sl;
    }
}