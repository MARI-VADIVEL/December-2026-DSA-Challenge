class MyCircularQueue {
    private final int[] slots;
    private int head;
    private int size;

    public MyCircularQueue(int k) {
        slots = new int[k];
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;
        slots[(head + size) % slots.length] = value;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;
        head = (head + 1) % slots.length;
        size--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : slots[head];
    }

    public int Rear() {
        return isEmpty() ? -1 : slots[(head + size - 1) % slots.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == slots.length;
    }
}
