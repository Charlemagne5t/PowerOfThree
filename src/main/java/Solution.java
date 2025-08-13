class Solution {
    public boolean isPowerOfThree(int n) {
        if(n <= 0) {
            return false;
        }
        int base = 1;
        while(base > 0 && base <=n) {
            if(base == n) {
                return true;
            }
            base *= 3;
        }
        return false;
    }
}