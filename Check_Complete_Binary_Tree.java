package Data_Structures_Concepts;

import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}

class Solution_Tree {
    boolean isCompleteBT(Node root) {
        // code here.
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        boolean nullFound = false;

        while(!q.isEmpty()){
            int size = q.size();

            for(int i=0;i<size;i++){
                Node curr = q.poll();
                if(curr==null){
                    nullFound = true;
                }
                else{
                    if(nullFound) return false;

                    q.add(curr.left);
                    q.add(curr.right);
                }
            }
        }
        return true;
    }
}
public class Check_Complete_Binary_Tree {
    static void main() {
        Node root = new Node(1);
        Node left = new Node(2);
        Node right = new Node(3);
        Node left_right = new Node(4);
        Node right_left = new Node(5);
        Node right_right = new Node(6);

        root.left = left;
        root.right = right;
        right.left = right_left;
        right.right = right_right;
        left.right = left_right;

        left.left = new Node(9);

        Solution_Tree sol = new Solution_Tree();
        boolean ans = sol.isCompleteBT(root);
        System.out.println(ans);
    }
}
