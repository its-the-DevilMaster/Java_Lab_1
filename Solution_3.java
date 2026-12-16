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

public class Solution_3 {

    // Insert node after position P
    static Node addNode(Node head, int p, int x) {

        Node newNode = new Node(x);
        Node temp = head;

        // Reach the node at index P
        for (int i = 0; i < p; i++) {
            temp = temp.next;
        }

        // Insert the new node
        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;

        return head;
    }

    // Print list from head to tail
    static void printForward(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Print list from tail to head
    static void printBackward(Node head) {
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Input linked list
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int p = sc.nextInt();

        // Insert node
        head = addNode(head, p, x);

        // Print updated list
        printForward(head);
        printBackward(head);

        sc.close();
    }
}
