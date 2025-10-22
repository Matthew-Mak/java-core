package lessons.lesson11.Task2;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class WorkerThread extends Thread {
    private final BlockingQueue<Runnable> taskQueue;
    private volatile boolean running = true;

    public WorkerThread(BlockingQueue<Runnable> queue) {
        this.taskQueue = queue;
    }

    @Override
    public void run() {
        while (running) {
            try {
                // Берем задачу из очереди и выполняем её
                Runnable task = taskQueue.take();
                task.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println(Thread.currentThread().getName() + " завершил работу.");
    }

    public void stopWorker() {
        running = false;
        this.interrupt();
    }
}

// Класс пула потоков
class SimpleThreadPool {
    private final BlockingQueue<Runnable> taskQueue;
    private final WorkerThread[] workers;
    private volatile boolean isShutdown = false;

    public SimpleThreadPool(int numberOfThreads) {
        taskQueue = new LinkedBlockingQueue<>();
        workers = new WorkerThread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {
            workers[i] = new WorkerThread(taskQueue);
            workers[i].setName("Worker-" + (i + 1));
            workers[i].start();
        }

        System.out.println("Пулл потоков создан с " + numberOfThreads + " потоками.");
    }

    public void submit(Runnable task) {
        if (isShutdown) {
            throw new IllegalStateException("Пулл потоков уже завершен!");
        }

        try {
            taskQueue.put(task);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void shutdown() {
        isShutdown = true;

        // Ожидаем выполнения всех задач
        while (!taskQueue.isEmpty()) {
            try {
                Thread.sleep(100); // Задержка, будто что-то работает
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Останавливаем все рабочие потоки
        for (WorkerThread worker : workers) {
            worker.stopWorker();
        }

        // Ждем завершения всех потоков
        for (WorkerThread worker : workers) {
            try {
                worker.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Пулл потоков завершен.");
    }
}

public class Main {
    public static void main(String[] args) {
        SimpleThreadPool pool = new SimpleThreadPool(10);

        for (int i = 1; i <= 20; i++) {
            final int taskNumber = i;

            pool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println("Задача " + taskNumber + " выполняется потоком: "
                        + Thread.currentThread().getName());

                    try {
                        // Имитируем работу
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    System.out.println("Задача " + taskNumber + " завершена.");
                }
            });
        }

        // Завершение пулла
        pool.shutdown();
        System.out.println("Все задачи выполнены!");
    }
}
