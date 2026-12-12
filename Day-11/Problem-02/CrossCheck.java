class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        java.util.Random random = new java.util.Random(622);
        for (int capacity = 1; capacity <= 8; capacity++) {
            MyCircularQueue q = new MyCircularQueue(capacity);
            java.util.ArrayDeque<Integer> model = new java.util.ArrayDeque<>();
            for (int step = 0; step < 400; step++) {
                if (random.nextBoolean()) {
                    int value = random.nextInt(1001);
                    boolean room = model.size() < capacity;
                    check(q.enQueue(value) == room);
                    if (room) model.addLast(value);
                } else {
                    check(q.deQueue() == (model.pollFirst() != null));
                }
                check(q.Front() == (model.isEmpty() ? -1 : model.getFirst()));
                check(q.Rear() == (model.isEmpty() ? -1 : model.getLast()));
                check(q.isFull() == (model.size() == capacity));
                check(q.isEmpty() == model.isEmpty());
            }
        }
    }
}
