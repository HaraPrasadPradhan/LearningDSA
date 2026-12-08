import java.util.*;

public class Stack_Operation_Linked_List {
    static class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public class Stack {
        public static Node head;

        public static boolean isEmpty() {
            if(head == null) {
                return true;
            }
            return false;
        }

        // Push Operation
        public static void push(int data) {
            Node newNode = new Node(data);
            if(isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // Pop Operation
        public static int pop() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }


            int top = head.data;
            head = head.next;
            System.out.println("Popped Element: " + top);
            return top;
        }


        // Peek Operation
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            int top = head.data;
            System.out.println("Top Element: " + top);
            return top;
        }
    }





    public static void main(String args[]) {
        Stack_Operation_Linked_List stackList = new Stack_Operation_Linked_List();
        Stack stack = stackList.new Stack();
        stack.push(2);
        stack.push(4);
        stack.push(6);
        stack.push(8);
        stack.peek();
        stack.pop();
        stack.peek();
    }
}
