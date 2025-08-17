import java.util.Iterator;
import java.util.Random;

public class Randoms implements Iterable<Integer> {
    protected Random random;
    protected int min;
    protected int max;

    public Randoms(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("MIN не может быть > MAX");
        }
        this.min = min;
        this.max = max;
        this.random = new Random();
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            @Override
            public boolean hasNext() {
                return true; // бесконечная последовательность
            }

            @Override
            public Integer next() {
                // генерируем случайное число
                return random.nextInt((max - min) + 1) + min;
            }
        };
    }
}