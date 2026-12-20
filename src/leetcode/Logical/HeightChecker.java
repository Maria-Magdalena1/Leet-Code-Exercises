package leetcode.Logical;

public class HeightChecker {
    public int heightChecker(int[] heights) {

        int max = heights[0];
        for (int h : heights) {
            if (h > max) {
                max = h;
            }
        }

        int[] count = new int[max + 1];

        for (int h : heights) {
            count[h]++;
        }

        int result = 0;
        int index = 0;
        for (int height = 1; height <= max; height++) {
            while (count[height] > 0) {
                if (heights[index] != height) {
                    result++;
                }

                index++;
                count[height]--;
            }
        }
        return result;
    }
}
