package com.xyy.lock8;

import java.util.concurrent.TimeUnit;

/**
 * 7、一个静态的同步方法，一个普通的同步方法，一个Phone对象，谁先打印 //1、打电话 2、发短信
 * 8、一个静态的同步方法，一个普通的同步方法，两个个Phone对象，谁先打印 //1、打电话 2、发短信
 */
public class Test4 {
    public static void main(String[] args) {
        //7
//        Phone4 phone = new Phone4();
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

        //8
        //两个对象的Class类模版只有一个，static，锁的是Class
       Phone4 phone = new Phone4();
       Phone4 phone2 = new Phone4();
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


class Phone4 {
    //静态同步方法 锁的是Class类模版
    public static synchronized void sendSms() {
        try {
            TimeUnit.SECONDS.sleep(4);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("发短信");
    }
    //普通同步方法 锁的是调用者
    public synchronized void call() {
        System.out.println("打电话");
    }

}
