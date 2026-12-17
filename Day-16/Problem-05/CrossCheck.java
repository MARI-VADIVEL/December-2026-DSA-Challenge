import java.util.List;
import java.util.ArrayList;
import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        Random rng = new Random(295);
        MedianFinder stream = new MedianFinder();
        List<Integer> sorted = new ArrayList<>();
        for (int i = 0; i < 400; i++) {
            int value = rng.nextInt(101) - 50;
            sorted.add(value);
            sorted.sort(Integer::compare);
            stream.addNum(value);
            double expected = (sorted.get(i/2) + sorted.get((i+1)/2)) / 2.0;
            if (stream.findMedian() != expected) throw new AssertionError(i);
        }
    }

}
