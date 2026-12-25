class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while(!seen.contains(n)) {
            if(n == 1) return true;
            seen.add(n);
            n = sumOfSquares(n);
        }
        return false;
        
    }

    int sumOfSquares(int n) {
        int sum = 0;

        while(n > 0) {
            int ld = n % 10;
            sum += (ld * ld);
            n /= 10;
        }
        return sum;
    }
}
