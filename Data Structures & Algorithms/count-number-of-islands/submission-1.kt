class Solution {
    fun numIslands(grid: Array<CharArray>): Int {
        val directions : Array<IntArray> = arrayOf(
            intArrayOf(0,1),intArrayOf(0,-1),intArrayOf(1,0),intArrayOf(-1,0)
        )
        var numberOfIslands = 0

        var r = 0
        var c = 0

        fun dfs(r: Int, c: Int) {
            grid[r][c] = '0'
            for(d in directions) {
                val newR = r + d[0]
                val newC = c + d[1]
                if(
                    newR < 0 || 
                    newR == grid.size ||
                    newC < 0 || 
                    newC == grid[0].size ||
                    grid[newR][newC] == '0'
                ) {
                    continue
                }
                dfs(newR,newC)
            }
        }


       for (r in grid.indices) {
            for (c in grid[r].indices) {
                if (grid[r][c] == '1') {
                    numberOfIslands++
                    dfs(r, c)
                }
            }
        }   

        return numberOfIslands
    }
}
