package com.future;

import java.util.concurrent.*;

public class CompletableFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3,3,
                10, TimeUnit.MINUTES, new ArrayBlockingQueue<>(10));
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            System.out.println(Thread.currentThread());
            return "Completable future completed!";
        }, executor).thenApply((res) -> {
            System.out.println(Thread.currentThread());
            return res + " chaining too!";
        }).thenApplyAsync((res) -> {
            System.out.println(Thread.currentThread());
            return res + " with different thread!";
        }).thenCompose((res) -> {
            return CompletableFuture.supplyAsync(() -> (res + " with compose"));
        });

        future.thenComposeAsync((res) -> {
            return CompletableFuture.supplyAsync(() -> " with compose");
        }).thenAccept(res -> System.out.println("All steps completed!"));
        System.out.println(future.get());
    }
}
