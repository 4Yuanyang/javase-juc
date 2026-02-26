package com.xyy.lock8;

import java.util.concurrent.TimeUnit;

/**
 * 8锁，就是关于锁的8个问题
 * 1、标准情况下，两个线程先打印 发短信还是打电话？ 1/发短信  2/打电话
 * 1、sendSms延迟4秒，两个线程先打印 发短信还是打电话？ 1/发短信  2/打电话
 */
public class Test1 {
    public static void main(String[] args) {
        //锁的存在 锁的是当前实例对象（this）。因为两个线程操作的是同一个 Phone 对象，所以它们必须排队，拿到锁的线程（A）不释放锁，另一个线程（B）只能一直等待。
        Phone phone = new Phone();
        new Thread(() -> {
            phone.sendSms();
        }, "A").start();

        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        new Thread(() -> {
            phone.call();
        }, "B").start();
    }

}

class Phone {
    //Synchronized 锁的对象是方法的调用者！
    //两个方法用的是同一个锁，谁先拿到锁，谁先执行完
    public synchronized void sendSms() {
        try {
            TimeUnit.SECONDS.sleep(4);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("发短信");
    }
    public synchronized void call() {
        System.out.println("打电话");
    }
}
