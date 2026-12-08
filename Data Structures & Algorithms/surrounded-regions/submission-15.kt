class Solution {
    fun solve(board: Array<CharArray>) {
        var visited = mutableSetOf<Pair<Int,Int>>()
        var destinations = arrayOf(
            arrayOf(1,0), arrayOf(-1,0),  arrayOf(0,-1), arrayOf(0,1), 
        )

        fun traverse(r:Int, c: Int) {
            val region = mutableSetOf<Pair<Int,Int>>().apply {add(r to c)}
            val que = ArrayDeque<Pair<Int,Int>>().apply {add(r to c)}
            var shouldSink = (r == 0 || r == board.size-1 || c ==0 || c == board[0].size-1).not()

            while(que.isNotEmpty()) {
                val cur = que.removeFirst()
                for(d in destinations) {
                    val dr = cur.first + d[0]
                    val dc = cur.second + d[1]

                    if(
                        dr < 0 || dr > board.size -1 || 
                        dc < 0 || dc > board[0].size -1 || 
                        region.contains(Pair(dr,dc)) ||
                        board[dr][dc] == 'X' 
                    ) continue

                    region.add(Pair(dr,dc)) 
                    que.add(Pair(dr,dc))

                     if(
                        dr == 0 || dr == board.size -1 || 
                        dc == 0 || dc == board[0].size -1
                    ) shouldSink = false
                } 
            }

            if(shouldSink) {
                for(ceil in region) {
                    board[ceil.first][ceil.second] = 'X'
                }
            } else {
                visited.addAll( region)
            }
        }


        for (r in board.indices) {
             for (c in board[0].indices) {
                if(board[r][c] == 'O' && !visited.contains(r to c)) traverse(r,c)
             }
        }
    }
}
