class NumberPrinter {
    private final int max;
    private int number = 1; // shared counter
    private final Object lock = new Object();

    public NumberPrinter(int max) {
        this.max = max;
    }

    public void printOdd() {
        synchronized (lock) {
            while (number <= max) {
                if (number % 2 == 0) {
                    try {
                        lock.wait(); // wait for odd turn
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.err.println("Thread interrupted: " + e.getMessage());
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " - Odd: " + number);
                    number++;
                    lock.notify(); // notify even thread
                }
            }
        }
    }

    public void printEven() {
        synchronized (lock) {
            while (number <= max) {
                if (number % 2 != 0) {
                    try {
                        lock.wait(); // wait for even turn
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.err.println("Thread interrupted: " + e.getMessage());
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " - Even: " + number);
                    number++;
                    lock.notify(); // notify odd thread
                }
            }
        }
    }
}

public class EvenOddThreadSync {
    public static void main(String[] args) {
        int maxNumber = 10;
        NumberPrinter printer = new NumberPrinter(maxNumber);

        Thread oddThread = new Thread(printer::printOdd, "OddThread");
        Thread evenThread = new Thread(printer::printEven, "EvenThread");

        oddThread.start();
        evenThread.start();
    }
}
