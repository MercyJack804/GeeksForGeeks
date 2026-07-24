/* Structure of Binary Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
}*/
class Solution {
    public int longestConsecutive(Node root){
    if (root == null) {
           return 0;
       }
       int max = 0;
       Queue<Node> q = new LinkedList<Node>();
       Queue<Integer> l = new LinkedList<Integer>();
       q.add(root);
       l.add(1);
       while (q.size() > 0) {
           Node node = q.poll();
           int len = l.poll();
           max = Math.max(max, len);
           if (node.left != null) {
               if (node.left.data == node.data + 1) {
                   l.add(len + 1);
               }
               else {
                   l.add(1);
               }
               q.add(node.left);
           }
           if (node.right != null) {
               if (node.right.data == node.data + 1) {
                   l.add(len + 1);
               }
               else {
                   l.add(1);
               }
               q.add(node.right);
           }
       }
       return max<=1 ? -1 : max;
}
}