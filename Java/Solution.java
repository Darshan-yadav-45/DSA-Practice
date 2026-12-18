
class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();

    
        while (i < n && Character.isWhitespace(s.charAt(i))) {
            i++;
        }

        
        int sign = 1;

        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }

     
        int result = 0;

        
        int limit = (sign == 1)? -Integer.MAX_VALUE : Integer.MIN_VALUE;

        while (i < n) {
            char ch = s.charAt(i);

            if (ch < '0' || ch > '9') {
                break;
            }

            int digit = ch - '0';

            
            if (result < limit / 10) {
                return (sign == 1)? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result *= 10;

            if (result < limit + digit) {
                return (sign == 1) ? Integer.MAX_VALUE: Integer.MIN_VALUE;
            }

            result -= digit;
            i++;
        }

        
        return (sign == 1) ? -result : result;
    }
}
