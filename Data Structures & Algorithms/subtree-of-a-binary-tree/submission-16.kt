/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isSubtree(root: TreeNode?, subRoot: TreeNode?, started: Boolean = false): Boolean {
        return when {
            root == null && subRoot == null -> true
            root == null && subRoot != null -> false
            root != null && subRoot == null -> false      
            else ->  {
                if(root!!.`val` == subRoot!!.`val` ) {
                    if(isSubtree(root.left, subRoot.left, true) && isSubtree(root.right, subRoot.right, true)) true 
                    else isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)
                }  else !started && (isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot))
            }
        }
    }
}
