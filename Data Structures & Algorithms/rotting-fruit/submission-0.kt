class Solution {
    fun orangesRotting(grid: Array<IntArray>): Int {
        var minutes = 0
        var normal = 0 

        val directions = arrayOf(
            intArrayOf(1,0),
            intArrayOf(-1,0),
            intArrayOf(0,1),
            intArrayOf(0,-1),
        )
        val rottenQueue = ArrayDeque<Pair<Int,Int>>()
        val rottenQueue2 = ArrayDeque<Pair<Int,Int>>()

        for(r in grid.indices) {
            for(c in grid[r].indices) {
                val backet = grid[r][c]
                if(backet == 2) {
                    rottenQueue.add(Pair(r,c))
                } else if(backet == 1){
                    normal++
                }
            }
        }

        fun bfs(queue: ArrayDeque<Pair<Int,Int>>, queue2: ArrayDeque<Pair<Int,Int>>) {
             while(queue.size > 0) {
                val (r,c ) = queue.removeFirst()
            
                for(d in directions) {
                    if(
                        r+d[0] < 0 ||
                        r+d[0] >= grid.size ||
                        c+d[1] < 0 ||
                        c+d[1] >= grid[0].size || 
                        grid[r+d[0]][c+d[1]] != 1
                    ) continue 

                    grid[r+d[0]][c+d[1]] = 2 
                    normal--
                    queue2.add(Pair(r+d[0],c+d[1]))
                }
            }
        }

        while(rottenQueue.size > 0 || rottenQueue2.size > 0) {
            if(rottenQueue.size > 0) {
                bfs(rottenQueue,rottenQueue2)
            } else {
                bfs(rottenQueue2,rottenQueue)
            }
            if((rottenQueue.size == 0 && rottenQueue2.size == 0).not()) {
                minutes++
            }
        }

        if(normal != 0) return -1 

        return minutes
    }
}
