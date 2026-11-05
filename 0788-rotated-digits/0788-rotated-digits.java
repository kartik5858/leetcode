class Solution {
    public int rotatedDigits(int n) {
        int count = 0;

        for (int i = 1; i <= n; i++) {
            int h = i;
            boolean changed = false;
            boolean invalid = false;

            while (h > 0) {
                int l = h % 10;
                h /= 10;

                if (l == 3 || l == 4 || l == 7) {
                    invalid = true;
                    break;
                }

                if (l == 2 || l == 5 || l == 6 || l == 9) {
                    changed = true;
                }
            }

            if (!invalid && changed) {
                count++;
            }
        }

        return count;
    }
}