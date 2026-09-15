class Solution{
    public int getCount(Node node, int bud)
    {
        //code here
        Queue<Node> q = new LinkedList<>();
        q.offer(node);
        int level = 0,ans=0;
        while(!q.isEmpty()){
            int l = q.size();
            level++;
            for(int i=0;i<l;i++){
                Node x = q.poll();
                if(x.left!=null) q.offer(x.left);
                if(x.right!=null) q.offer(x.right);
                if(x.left==null && x.right==null){
                    bud-=level;
                    if(bud<0) return ans;
                    ans++;
                }
            }
        }
        return ans;
    }
}