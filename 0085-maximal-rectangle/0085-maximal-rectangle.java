class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            int[] arr = new int[m];
            for (int j = i; j < n; j++) {
                for (int k = 0; k < m; k++) {
                    if (matrix[j][k] == '0') {
                        arr[k] = 0;
                    } else {
                        arr[k]++;
                    }
                }
                for (int k = 0; k < m; k++) {
                    if (arr[k] > 0) {
                        int min = arr[k];
                        for (int l = k; l < m; l++) {
                            min = Math.min(min, arr[l]);

                            if (min == 0) {
                                break;
                            }
                            int area = min * (l - k + 1);
                            ans = Math.max(ans, area);
                        }
                    }
                }
            }
        }

        return ans;
    }
}



