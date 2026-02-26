package com.xyy.lock8;

import java.util.concurrent.TimeUnit;

/**
 * 3、发短信还是hello？ 1/发短信  2/打电话
 * 4、两个对象，两个同步放啊发，发短信还是打电话？ //打电话
 */
public class Test2 {
    public static void main(String[] args) {
        //3
//        Phone2 phone = new Phone2();
//        new Thread(() -> {
//            phone.sendSms();
//        }, "A").start();
//
//        try {
//            TimeUnit.SECONDS.sleep(1);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        new Thread(() -> {
//            phone.hello();
//        }, "B").start();

        //4
        Phone2 phone = new Phone2();
        Phone2 phone2 = new Phone2();
        new Thread(() -> {
            phone.sendSms();
        }, "A").start();

        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        new Thread(() -> {
            phone2.call();
        }, "B").start();
    }

}

class Phone2 {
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

    //这里没有锁，不是同步方法，不受锁的影响
    public void hello() {
        System.out.println("hello");
    }
}
