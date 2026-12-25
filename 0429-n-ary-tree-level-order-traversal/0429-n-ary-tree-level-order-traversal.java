/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/
/*
Example 1 :
 * nodeName.children will give the list of all the children
 * we have the root given to us (we can access thier children) 
 1 -> {2,3,4}
 2 -> {}
 3 -> {5,6}
 4 -> {}
 5 -> {}
 6 -> {}

*/
// [1]
// record the level size process each children list (push it into the queue) for each node and print it as you process

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;
//[2,4, 4, 5] size = 3
        ArrayDeque<Node> q = new ArrayDeque<>();
        // root is level 1
        q.offer(root);

        while(! q.isEmpty()){
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            // processing each node at the current level
            for(int i = 0; i<size; i++){
                Node cur = q.poll();
                level.add(cur.val);
                for(Node child : cur.children){
                    q.offer(child);
                }
            }
            res.add(level);
        }

        return res;

    }
}