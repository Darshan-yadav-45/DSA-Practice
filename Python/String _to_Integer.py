
class Solution:
    def myAtoi(self, s: str) -> int:
        INT_MAX = 2**31 - 1
        INT_MIN = -(2**31)

        i = 0
        n = len(s)

        # Step 1: Skip leading spaces
        while i < n and s[i].isspace():
            i += 1

        # Step 2: Check sign
        sign = 1

        if i < n and (s[i] == '+' or s[i] == '-'):
            if s[i] == '-':
                sign = -1
            i += 1

        # Step 3: Read digits manually
        result = 0

        while i < n and '0' <= s[i] <= '9':
            digit = ord(s[i]) - ord('0')
            result = result * 10 + digit
            i += 1

            # Step 4: Check 32-bit range
            if sign * result > INT_MAX:
                return INT_MAX

            if sign * result < INT_MIN:
                return INT_MIN

        return sign * result
