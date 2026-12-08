class Solution {
    fun minNumberOperations(target: IntArray): Int {
        fun rec(l: Int, r: Int, h: Int): Int {
            if (l > r) return 0

            var minIdx = l
            for (i in l + 1..r) {
                if (target[i] < target[minIdx]) {
                    minIdx = i
                }
            }

            var res = target[minIdx] - h
            res += rec(l, minIdx - 1, target[minIdx])
            res += rec(minIdx + 1, r, target[minIdx])

            return res
        }

        return rec(0, target.size - 1, 0)
    }
}