class Solution {
    public int calPoints(String[] operations) {
        int i = 0;
        int[] ans = new int[operations.length];

        for (String ch : operations) {
            if (ch.equals("+")) {
                ans[i] = ans[i - 1] + ans[i - 2];
                i++;
            } else if (ch.equals("D")) {
                ans[i] = ans[i - 1] * 2;
                i++;
            } else if (ch.equals("C")) {
                ans[--i] = 0;
            } else {
                ans[i++] = Integer.parseInt(ch);
            }
        }

        int sum = 0;
        for (int j = 0; j < i; j++) {
            sum += ans[j];
        }
        return sum;
    }
}