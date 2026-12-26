class Solution {
    public int reverse(int x) {
        int y = 0;

        while(x != 0) {
            int ld = x % 10;

            if(y > Integer.MAX_VALUE / 10 ||
              (y == Integer.MAX_VALUE / 10 && ld > 7)) {
                return 0;
            }

            if(y < Integer.MIN_VALUE / 10 ||
              (y == Integer.MIN_VALUE / 10 && ld < -8)) {
                return 0;
            }

            y = y * 10 + ld;
            x /= 10;
        }

        return y;
    }
}