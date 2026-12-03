import java.util.*;

public class Stack_Operation_ArrayList {
    class Stack {
        ArrayList<Integer> list = new ArrayList<>();

        
        public boolean isEmpty() {
            if(list.size() == 0) {
                return true;
            }
            return false;
        }
        // Push Operation
        public void push(int data) {
            list.add(data);
        }


        // Pop Operation
        public int pop() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            System.out.println("Popped element: " + list.get(list.size() - 1));
            list.remove(list.size() - 1);
            return list.get(list.size() - 1);
        }





        // Peek Operation
        public int peek() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            System.out.println("Top element: " + list.get(list.size() - 1));
            return list.get(list.size() - 1);
        }
    }

    public static void main(String args[]) {
        Stack_Operation_ArrayList stackList = new Stack_Operation_ArrayList();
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
