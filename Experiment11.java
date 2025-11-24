import java.util.Random;

class NumberGenerator extends Thread {
    public void run() {
        Random rand = new Random();

        while (true) {
            int num = rand.nextInt(100); // random number
            System.out.println("\nGenerated Number: " + num);

            if (num % 2 == 0) {
                new SquareThread(num).start();
            } else {
                new CubeThread(num).start();
            }

            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class SquareThread extends Thread {
    int number;

    SquareThread(int num) {
        number = num;
    }

    public void run() {
        System.out.println("Even Number → Square: " + (number * number));
    }
}

class CubeThread extends Thread {
    int number;

    CubeThread(int num) {
        number = num;
    }

    public void run() {
        System.out.println("Odd Number → Cube: " + (number * number * number));
    }
}

public class Experiment11 {
    public static void main(String[] args) {
        NumberGenerator t = new NumberGenerator();
        t.start();
    }
}
