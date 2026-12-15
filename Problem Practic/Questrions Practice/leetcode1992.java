
class Solution {

    int maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    maxRow = i;
                    maxCol = j;

                    dfs(land, i, j);

                    result.add(new int[]{
                        i, j, maxRow, maxCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    void dfs(int[][] land, int i, int j) {

        int m = land.length;
        int n = land[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n ||
            land[i][j] == 0) {
            return;
        }

        land[i][j] = 0;

        maxRow = Math.max(maxRow, i);
        maxCol = Math.max(maxCol, j);

        dfs(land, i + 1, j);
        dfs(land, i - 1, j);
        dfs(land, i, j + 1);
        dfs(land, i, j - 1);
    }
}
