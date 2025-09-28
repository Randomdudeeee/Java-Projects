public class Activity {
    private int max;
    private int[] Stack;
    private int top;

    public Activity(int size) {
        max = size;
        Stack = new int[max];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }
    
    public boolean isFull() {
        return top == max;
    }

    public void push(int value) {
        if (isFull()) {
            System.out.println("Can't add more");
        } else {
            System.out.println("pushed " + value);
            Stack[++top]=value;
        }
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("No more left");
            return -1;
        } else {
            System.out.println("popped " + Stack[top]);
            return Stack[top--];
        }
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Empty");
            return -1;
        } else {
            System.out.println("Top element: " + Stack[top]);
            return Stack[top];
        }
    }

    public void Display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("");
            System.out.println("Elements:");
            for (int element:Stack) {
                System.out.println(element);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Activity stack = new Activity(6);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.pop();
        stack.pop();
        stack.peek();
        stack.push(6);
        stack.push(7);
        stack.push(8);
        stack.Display();
    }
}
