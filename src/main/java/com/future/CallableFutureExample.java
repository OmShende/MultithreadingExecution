package com.future;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CallableFutureExample {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3,3,
                10, TimeUnit.MINUTES, new ArrayBlockingQueue<>(10));

        Future<List<Integer>> future = executor.submit(() -> {
            List<Integer> res = new ArrayList<>();
            res.add(300);
            return res;
        });

        try{
            List<Integer> list = future.get();
            System.out.println(list);
        } catch (Exception e) {

        }
    }
}
