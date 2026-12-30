class Solution {
    public int alternateDigitSum(int n) {
        int sum = 0;
        int count = 0;
        int temp = n;
        while(temp > 0) {
            count++;
            temp = temp / 10;
        }
        while(n > 0) {
            int num = n % 10;
        if(count % 2 == 0) {
                sum = sum - num;
            } else {
                sum = sum + num;
            }
        n = n / 10;
            count--;
        }
        return sum;
    }
}