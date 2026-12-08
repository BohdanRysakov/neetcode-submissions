class Solution {
    fun isPalindrome(x: Int): Boolean {
        if(x<0) return false
        if(x>=0 && x <10) return true
        if(x % 10 == 0 ) return false
    
        var x = x.toLong()
        var tmp = 0
        var power = 1L

        var result = true
        while(x >= 10*power) {
            power *=10
        }

        while (x!=0L) {
            val first: Long = (x / power)
            val last: Long = (x % 10).toLong()
            
            if(first != last) {
                result = false 
                break
            }

            x = ((x%power)/10)
            power /= 100
        }

        return result
    }
}
