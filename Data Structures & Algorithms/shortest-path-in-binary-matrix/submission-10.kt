class Solution {
    fun shortestPathBinaryMatrix(grid: Array<IntArray>): Int {
        if(grid[0][0] == 1) return -1
        if(grid[0][0] == 0 && grid.size ==1 && grid[0].size==1) return 1
        var shortestPath = -1   

        val directions = arrayOf(
            intArrayOf(1,0),
            intArrayOf(-1,0),
            intArrayOf(0,1),
            intArrayOf(0,-1), 
            intArrayOf(1,1), 
            intArrayOf(1,-1), 
            intArrayOf(-1,-1), 
            intArrayOf(-1,1), 
            )

        val visited = mutableSetOf<Pair<Int,Int>>()
        val deq = ArrayDeque<Triple<Int,Int,Int>>()
        deq.add(Triple(0,0,1)) 

        while(deq.size > 0 && shortestPath == -1) {
            var (r,c,path) = deq.removeFirst()

            if(r == grid.size -1 && c == grid[0].size-1) {
                shortestPath = path
            }

            for(d in directions) {
                if(
                    r + d[0] < 0 ||
                    r + d[0] >= grid.size ||
                    c + d[1] < 0 ||
                    c + d[1] >= grid[0].size ||
                    visited.contains(Pair(r+d[0], c+d[1])) ||
                    grid[r+d[0]][c+d[1]] == 1 
                ) continue
                var newPath = path +1
                visited.add(Pair(r,c))
                deq.add(Triple(r+d[0], c+d[1], newPath))
            }
        }

        return shortestPath
    }
}
