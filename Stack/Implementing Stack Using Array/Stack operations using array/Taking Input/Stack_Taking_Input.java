import java.util.*;

public class Stack_Taking_Input {
    public int arr[];
    public int top;
    public int capacity;
    public Stack_Taking_Input(int capa) {
        capacity = capa;
        arr = new int[capacity];
        top = -1;
    }


    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the capacity of Stack: ");
        int capacity = sc.nextInt();
        Stack_Taking_Input list = new Stack_Taking_Input(capacity);
        for(int i = 0; i < capacity; i++) {
            System.out.println("Enter the element to be pushed to the stack: ");
            int element = sc.nextInt();
            list.push(element);
        }
        list.peek();
        list.pop();
        list.peek();
        sc.close();
    }




    public void push(int element) {
        if(top == capacity - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = element;
    }

    public int pop() {
        if(top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int element = arr[top];
        top--;
        // System.out.println(element);
        return element;
    }

    public int peek() {
        if(top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        System.out.println("Top element: " + arr[top]);
        return arr[top];
    }
}
