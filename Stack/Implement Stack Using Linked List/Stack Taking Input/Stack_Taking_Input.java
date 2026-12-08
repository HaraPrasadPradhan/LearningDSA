import java.util.*;

public class Stack_Taking_Input {
    public static Node head;

    class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    class Stack {
        public boolean isEmpty() {
            if(head == null) {
                System.out.println("Stack Underflow");
                return true;
            }
            return false;
        }

        public void push(int data) {
            Node newNode = new Node(data);
            if(isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        public int pop() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            int data = head.data;
            head = head.next;
            System.out.println("Popped Element: " + data);
            return data;
        }

        public int peek() {
            if(isEmpty()) {
                return -1;
            }
            int data = head.data;
            System.out.println("Top Element: " + data);
            return data;
        }
    }

    public static void main(String args[]) {
        Stack_Taking_Input stackList = new Stack_Taking_Input();
        Stack stack = stackList.new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements to push into the stack: ");
        int size = sc.nextInt();
        for(int i = 0; i < size; i++) {
            System.out.println("Enter the element to push into the stack: ");
            int value = sc.nextInt();
            stack.push(value);
        }
        stack.peek();
        stack.pop();
        stack.peek();
        sc.close();
    }
}
