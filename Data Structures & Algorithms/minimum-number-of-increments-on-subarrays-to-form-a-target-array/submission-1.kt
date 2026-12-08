class Solution {
    fun minNumberOperations(target: IntArray): Int {
       var ops = target[0]
       for (i in 1 until target.size) ops += max(0, target[i] - target[i - 1])
       return ops
    }
}
