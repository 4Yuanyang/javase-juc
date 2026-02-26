package com.xyy.lock8;

import java.util.concurrent.TimeUnit;

/**
 * 5、只有一个Phone对象，发短信还是打电话？ 1/发短信  2/打电话
 * 6、两个Phone对象，发短信还是打电话？ 1/发短信  2/打电话
 */
public class Test3 {
    public static void main(String[] args) {
        //5
//        Phone3 phone = new Phone3();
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
//            phone.call();
//        }, "B").start();

        //6
        //两个对象的Class类模版只有一个，static，锁的是Class
        Phone3 phone = new Phone3();
        Phone3 phone2 = new Phone3();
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

/**
 * phone3唯一的一个Class对象
 */
class Phone3 {
    /*
        Synchronized锁的对象是方法的调用者
        static 静态方法
        类一加载就有了！锁的是Class
     */
    public static synchronized void sendSms() {
        try {
            TimeUnit.SECONDS.sleep(4);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("发短信");
    }
    public static synchronized void call() {
        System.out.println("打电话");
    }

}
