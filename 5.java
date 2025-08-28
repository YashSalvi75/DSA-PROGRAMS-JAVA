 // Program 5: Dequeue using Arrays
class Dequeue {
    int[] arr;
    int front, rear, size;

    Dequeue(int size) {
        arr = new int[size];
        front = -1;
        rear = 0;
        this.size = size;
    }

    void insertFront(int key) {
        if ((front == 0 && rear == size - 1) || (front == rear + 1)) {
            System.out.println("Overflow");
            return;
        }
        if (front == -1) {
            front = rear = 0;
        } else if (front == 0)
            front = size - 1;
        else
            front--;
        arr[front] = key;
    }

    void insertRear(int key) {
        if ((front == 0 && rear == size - 1) || (front == rear + 1)) {
            System.out.println("Overflow");
            return;
        }
        if (front == -1)
            front = rear = 0;
        else if (rear == size - 1)
            rear = 0;
        else
            rear++;
        arr[rear] = key;
    }

    void deleteFront() {
        if (front == -1) {
            System.out.println("Underflow");
            return;
        }
        if (front == rear)
            front = rear = -1;
        else if (front == size - 1)
            front = 0;
        else
            front++;
    }

    void deleteRear() {
        if (front == -1) {
            System.out.println("Underflow");
            return;
        }
        if (front == rear)
            front = rear = -1;
        else if (rear == 0)
            rear = size - 1;
        else
            rear--;
    }

    void display() {
        if (front == -1) {
            System.out.println("Queue Empty");
            return;
        }
        System.out.print("Deque: ");
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % size;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Dequeue dq = new Dequeue(5);
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertFront(5);
        dq.display();
        dq.deleteFront();
        dq.display();
    }
}
