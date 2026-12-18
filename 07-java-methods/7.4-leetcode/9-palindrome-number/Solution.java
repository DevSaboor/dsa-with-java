class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers are never palindromes, and a number ending in 0
        // can only be a palindrome if it is 0 itself.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;

        // Move digits from x to reversedHalf until we pass the middle.
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x = x / 10;
        }

        // Even digit count: x == reversedHalf
        // Odd digit count:  the middle digit sits at the end of reversedHalf
        return x == reversedHalf || x == reversedHalf / 10;
    }
}
