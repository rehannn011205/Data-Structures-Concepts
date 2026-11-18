import java.util.ArrayList;
import java.util.Collections;

class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}

class Solution {
    public static Node sortLL(Node head) {
        // code here
        Node temp = head;
        ArrayList<Integer> list = new ArrayList<>();

        while(temp!=null){
            list.add(temp.data);
            temp = temp.next;
        }

        Collections.sort(list);

        temp = head;
        for(int num : list){
            temp.data = num;
            temp = temp.next;
        }
        return head;
    }
}

public class SortALinkedList {
    static void main() {
        Node n1 = new Node(9);
        Node n2 = new Node(9);
        Node n3 = new Node(9);
        Node n4 = new Node(9);
        Node n5 = new Node(9);
        Node n6 = new Node(9);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;

        Node sorted = Solution.sortLL(n1);
    }
}
