public class Main {
    public static void main(String[] args) {
        for (int r : new Randoms(69, 666)) {
            System.out.println("Случайное число: " + r);
            if (r == 100) {
                System.out.println("Выпало число 666, давайте на этом и закончим \uD83D\uDE00");
                break;
            }
        }
    }
}