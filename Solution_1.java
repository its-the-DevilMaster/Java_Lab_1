
package Java_Lab_1;

import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

public class Solution_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create Doubly Linked List
        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            Node newNode = new Node(value);

            // First node
            if (head == null) {
                head = newNode;
                tail = newNode;
            }

            // Insert node at the end
            else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Print from head to tail
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        // Print from tail to head
        temp = tail;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }

        System.out.println();

        sc.close();
    }
}
