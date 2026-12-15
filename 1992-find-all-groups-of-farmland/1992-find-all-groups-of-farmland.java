class Solution {
    //so for this problm na, we have a grid of 0s (forest) and 1s (farmland).. every group of 1s is guaranteed to be a neat rectangle and no two groups touch each other!
    //we need to return [topRow, leftCol, bottomRow, rightCol] for every rectangle of 1s..
    //since we scan row by row from top-left to bottom-right, the VERY FIRST 1 we hit in any group is ALWAYS its top-left corner (i, j)!!
    //and because every group is a full rectangle, we dont even need DFS or BFS.. just walk straight right from (i, j) while seeing 1s to find the rightmost column c2, and walk straight down from (i, j) while seeing 1s to find the bottommost row r2!!
    //once we have (i, j) and (r2, c2), just turn all 1s inside that rectangle into 0s so we dont count the same farm again later simple!!
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0) {
                    continue; //forest or already visited farm, skip it
                }
                int r2 = i; //top-left row is i, now walk straight down to find bottom row
                while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                    r2++;
                }
                int c2 = j; //top-left col is j, now walk straight right to find right col
                while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                    c2++;
                }
                res.add(new int[]{i, j, r2, c2}); //save [topLeftRow, topLeftCol, bottomRightRow, bottomRightCol]
                //mark the whole rectangle as 0 (visited) so our outer loops skip it later
                for (int r = i; r <= r2; r++) {
                    for (int c = j; c <= c2; c++) {
                        land[r][c] = 0;
                    }
                }
            }
        }
        return res.toArray(new int[res.size()][]); //convert list of int[] into normal 2D int[][] array
    }
}