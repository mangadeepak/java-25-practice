package thread;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

class Task1 extends Thread {
    public void run() {
        System.out.println("Thread 1: Started");
        IntStream.range(101, 150).forEach(num -> {
            System.out.print(num + " ");
            /*  try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } */
        });
        System.out.println("\nThread 1: End");
    }
}

class Task2 implements Runnable {
    @Override 
    public void run() {
        System.out.println("Thread 2: Started");
        IntStream.range(201, 250).forEach(num -> {
            System.out.print(num + " ");
            /* try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } */
        });
        System.out.println("\nThread 2: End");
    }
}

class CallableTask implements Callable<String> {

    private String threadName;
    private int startRange;

    CallableTask(String threadName, int startRange) {
        this.threadName = threadName;
        this.startRange = startRange;
    }


    @Override
    public String call() throws Exception {
        Thread.sleep(1000);
        IntStream.range(startRange, startRange + 50).forEach(num -> System.out.print(num + " "));
        return "Hello Deepak, from thread with name as " + threadName;
    }

}


public class ExecutorServiceRunner {

    public static void runSingleThreadExecutor() {
        // This will helps in running all configured task 1 by one
        try(ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            executorService.execute(new Task1());
            executorService.execute(new Thread(new Task2()));
        }
    }

    public static void runMultipleThreadExecutor() {
        // This will helps in defining how many threads will be active a time. 
        // Here 3 task created but only 2 will be active at a time
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(new Task1());
        executorService.execute(new Task1());
        executorService.execute(new Thread(new Task2()));
        executorService.shutdown();
    }

    public static void runCallable() throws InterruptedException, ExecutionException {
        // This will helps in returning data from after thread execution completed
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<String> messageFromThread = executorService.submit(new CallableTask("CallableThread", 101));
        System.out.println(messageFromThread.get());
        executorService.shutdown();
    }

    public static void runMultipleCallable() throws InterruptedException, ExecutionException {
        // This will helps in returning data from after thread execution completed
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        List<CallableTask> list = List.of(new CallableTask("CallableThread1", 101), new CallableTask("CallableThread2", 201), new CallableTask("CallableThread3", 301));
        List<Future<String>> messagesFromThread = executorService.invokeAll(list);
        System.out.println("\nMessages from threads are as follow: ");
        for(Future<String> message : messagesFromThread) {
            System.out.println(message.get());
        }
        executorService.shutdown();
    }

    public static void runAnyCallable() throws InterruptedException, ExecutionException {
        // This will helps in returning data from after thread execution completed
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        List<CallableTask> list = List.of(new CallableTask("CallableThread1", 101), new CallableTask("CallableThread2", 201), new CallableTask("CallableThread3", 301));
        String messageFromThread = executorService.invokeAny(list);
        System.out.println("\nMessages from threads are as follow: ");
        System.out.println(messageFromThread);
        executorService.shutdown();
    }

    private static void runVirtualThreads() throws InterruptedException {
        //Virtual threads are one created in JVM unlike other threads which are OS based. Benefits: Cost and Performace efficient, cheap context switch
        try(ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {
            executorService.execute(new Task1());
            executorService.execute(new Task1());
            executorService.execute(new Task2());
            executorService.close();
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        //ExecutorServiceRunner.runSingleThreadExecutor();
        //ExecutorServiceRunner.runMultipleThreadExecutor();
        //ExecutorServiceRunner.runCallable();
        //ExecutorServiceRunner.runMultipleCallable();
        //ExecutorServiceRunner.runAnyCallable();
        ExecutorServiceRunner.runVirtualThreads();
    }
}
