/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null)
         return null;
        HashMap<Node,Node>map=new HashMap<>();
        Node n=new Node(node.val,new ArrayList<Node>());
        Queue<Node>q=new ArrayDeque<>();
        map.put(node,n);
        q.offer(node);
        while(!q.isEmpty())
        {
            Node temp=q.poll();
            Node t=map.get(temp);
            for(Node x:temp.neighbors)
            {
                if(map.containsKey(x))
                  t.neighbors.add(map.get(x));
                else
                {
                    Node y=new Node(x.val,new ArrayList<Node>());
                    t.neighbors.add(y);
                    map.put(x,y);
                    q.offer(x);
                }
            }
        }
        return n;        
    }
}