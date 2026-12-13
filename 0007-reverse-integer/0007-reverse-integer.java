class Solution {
    public int reverse(int x) {
        /*
        eg. num = 123
        res = 1;
        until num = 0
            lastDigit = num % 10
            res = res*10
            res += lastDigit
            nums = num/10
        
        
        
        */

        int res = 0;

        while(x != 0){
            int lastDigit = x % 10;
            x = x/10;
            // Check positive and negative 32-bit overflow before updating res
            if (res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                return 0;
            }
            if (res < Integer.MIN_VALUE / 10 || (res == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
                return 0;
            }

            res = res* 10;
            res += lastDigit;
        }

        
        return res;
    }
}