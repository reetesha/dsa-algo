package com;

public class servicenow {

    public static void main(String args[]){
        /*Printer printer = new Printer();

        Printer thread1 = new Printer();
        Thread t1 = new Thread(thread1);
        t1.start();

        Thread2 thread2 = new Thread2();
        Thread t2 = new Thread(thread2);
        t2.start();*/
    }


}
class Printer{
    boolean helloTrun=true;
    class Thread1 implements Runnable{
        public void run(){
            for(int i=0;i<5;i++){
                System.out.println("Hello");
            }
        }
    }


    class Thread2 implements Runnable{
        public void run(){
            for(int i=0;i<5;i++){
                System.out.println("World");
            }
        }
    }
}

