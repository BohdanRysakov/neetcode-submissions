class Solution {
    fun minNumberOperations(target: IntArray): Int {
        fun localOps(l:Int, r:Int, h:Int) : Int {
            if(l > r) return  0
            var localMin = l

            for(i in l+1..r) {
                if(target[localMin] > target[i]) localMin = i
            }
            var ops = target[localMin] - h

            ops += localOps(l, localMin-1, target[localMin]) 
            ops += localOps(localMin+1, r, target[localMin]) 

            return ops
        }

        return localOps(0, target.size-1,0)
    }
}
