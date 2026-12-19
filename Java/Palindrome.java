class Palindrome {
    public boolean isPalindrome(int x) {

        if (x < 0) {
            return false;
        }

        if (x != 0 && x % 10 == 0) {
            return false;
        }
        int R = 0;
        while (x > R) {
            int digit = x % 10;
            R = R * 10 + digit;
            x /= 10;
        }
        return x == R || x == R / 10;
    }
}
