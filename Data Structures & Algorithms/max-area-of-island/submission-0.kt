class Solution {
    fun maxAreaOfIsland(grid: Array<IntArray>): Int {
        val directions = arrayOf(intArrayOf(1,0),intArrayOf(-1,0),intArrayOf(0,1),intArrayOf(0,-1))
        var maxArea = 0

        fun dfs(r:Int, c:Int, currentMax:Int): Int{
            var currentMax = 0
            if(
                r < 0 || c < 0 || r >= grid.size || c >= grid[0].size || grid[r][c] == 0
            ) return 0 

            grid[r][c] = 0

            for (d in directions) {
                currentMax += dfs(r+d[0], c+d[1], currentMax)
            }

            currentMax++

            return currentMax
        }

        for (r in grid.indices) {
            for(c in grid[0].indices) {
                maxArea = max(maxArea, dfs(r,c,0))
            }
        }


        return maxArea
    }
}
