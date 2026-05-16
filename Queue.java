public class Queue {
    int front = 0;
    int rear = 0;
    int size = 0;
    int[] queue = new int[5];

    public void enQueue(int data) {
        if (size == queue.length) {
            System.out.println("Queue is full!");
            return;
        }
        queue[rear] = data;
        rear = (rear + 1) % queue.length;
        size++;
    }

    public int deQueue() {
        if (size == 0) {
            System.out.println("Queue is empty!");
            return -1;
        }
        int data = queue[front];
        front = (front + 1) % queue.length;
        size--;
        return data;
    }

    public void show() {
        System.out.print("Elements : ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % queue.length] + " ");
        }
        System.out.println();
    }
    public int getSize()
    {
        return size;
    }
    public Boolean isEmpty()
    {
        return (getSize()==0);
    }
    public Boolean isFull()
    {
        return getSize()==5;
    }
}
