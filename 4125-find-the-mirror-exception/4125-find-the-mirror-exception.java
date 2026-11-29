class Solution {
    public int reverse(int n) {
        int x = 0;
        while (n > 0) {
            x = x * 10 + n % 10;
            n = n / 10;
        }
        return x;
    }

    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);  // Changed
        }

        for (int num : nums) {
            if (!set.contains(reverse(num))) {
                return num;
            }
        }

        return -1;
    }
}