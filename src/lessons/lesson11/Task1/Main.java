package lessons.lesson11.Task1;

import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class Publisher implements Runnable {
    private final BlockingQueue<String> queue;
    private volatile boolean running = true;

    public Publisher(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (running) {
            try {
                String word = scanner.nextLine();
                queue.put(word);

                // Если введено exit, останавливаем Publisher
                if (word.equalsIgnoreCase("exit")) {
                    running = false;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        scanner.close();
    }
}

class Subscriber implements Runnable {
    private final BlockingQueue<String> queue;
    private volatile boolean running = true;

    public Subscriber(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (running) {
            try {
                String word = queue.take();

                // Если получили exit, останавливаемся БЕЗ вывода
                if (word.equalsIgnoreCase("exit")) {
                    running = false;
                } else {
                    System.out.println(word);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}


public class Main {
    public static void main(String[] args) {
        BlockingQueue<String> queue = new LinkedBlockingQueue<>();

        Publisher publisher = new Publisher(queue);
        Subscriber subscriber = new Subscriber(queue);

        Thread publisherThread = new Thread(publisher, "Publisher-Thread");
        Thread subscriberThread = new Thread(subscriber, "Subscriber-Thread");

        subscriberThread.start();
        publisherThread.start();

        try {
            publisherThread.join();
            subscriberThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Программа завершена.");
    }
}