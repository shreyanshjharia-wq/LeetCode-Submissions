class Solution {
    public int digitFrequencyScore(int n) {
           int m = n;
        int sum = 0;
        while (m > 0) {
            int d = m % 10;
            sum += d;
            m = m / 10;

        }
        return sum;
    }
}