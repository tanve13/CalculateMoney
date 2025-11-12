class Solution {
    public int totalMoney(int n) {
        int total = 0;
        int weeks = n / 7;
        int days = n % 7;
       
        // Week 0 starts at 1, Week 1 starts at 2, etc.
        total += (weeks * 28) + (7 * (weeks * (weeks - 1) / 2));
        
        // Remaining days in the next (incomplete) week
        int start = weeks + 1;
        for (int i = 0; i < days; i++) {
            total += start + i;
        }
        
        return total;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.totalMoney(4));   // 10
        System.out.println(sol.totalMoney(10));  // 37
        System.out.println(sol.totalMoney(20));  // 96
    }
}
