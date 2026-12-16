import java.util.Scanner;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

public class Q3 {
    static Node insertAfterK(Node head, int x, int k) {
        Node newNode = new Node(x);
        Node temp = head;
        int cnt = 0;

        while (temp != null && cnt < k) {
            temp = temp.next;
            cnt++;
        }

        if (temp != null) {
            newNode.next = temp.next;
            newNode.prev = temp;
            if (temp.next != null) {
                temp.next.prev = newNode;
            }
            temp.next = newNode;
        }

        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node node = new Node(sc.nextInt());
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                node.prev = tail;
                tail = node;
            }
        }

        int x = sc.nextInt();
        int k = sc.nextInt();

        head = insertAfterK(head, x, k);

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            tail = temp;
            temp = temp.next;
        }
        System.out.println();

        while (tail != null) {
            System.out.print(tail.val + " ");
            tail = tail.prev;
        }
    }
}
