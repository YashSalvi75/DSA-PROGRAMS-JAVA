import java.util.Stack;

public class QueueUsingTwoStacks1 {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    void enqueue(int x) {
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        s1.push(x);

        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }
    }

    int dequeue() {
        if (s1.isEmpty())
            return -1;
        return s1.pop();
    }

    public static void main(String[] args) {
        QueueUsingTwoStacks1 q = new QueueUsingTwoStacks1();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Dequeued: " + q.dequeue());
    }
}
