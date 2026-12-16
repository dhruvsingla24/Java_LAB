import java.util.Scanner;

public class Q2 {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);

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
        int y = sc.nextInt(); 

        Node newHead = new Node(x);
        if (head != null) {
            newHead.next = head;
            head.prev = newHead;
            head = newHead;
        } else {
            head = newHead;
            tail = newHead;
        }

        Node newTail = new Node(y);
        if (tail != null) {
            tail.next = newTail;
            newTail.prev = tail;
            tail = newTail;
        } else {
            head = newTail;
            tail = newTail;
        }

        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.next != null) {
                System.out.print(" ");
            }
            curr = curr.next;
        }
        System.out.println();

        curr = tail;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.prev != null) {
                System.out.print(" ");
            }
            curr = curr.prev;
        }
        System.out.println();

        sc.close();
    }
}
