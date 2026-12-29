class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();

        int left = 0;
        int right = s.length()-1;

        while(left < right) {
            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);

            if(!isAlpha(leftChar)) {
                left++;
            } else if(!isAlpha(rightChar)) {
                right--;
            } else if(leftChar == rightChar) {
                left++;
                right--;
            } else {
                break;
            }
        }

        return left >= right;
    }

    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
}
