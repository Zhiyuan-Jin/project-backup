package de.tum.in.ase.eist;

public class Main {

    public static void main(String[] args) {
        System.out.println("Application started");
        createDeadlock(new SwimmingPool());
        System.out.println("Application ended");

    }

    public static void createDeadlock(SwimmingPool swimmingPool) {
        // TODO: task 2
        Swimmer swimmer1=new Swimmer();
        Swimmer swimmer2=new Swimmer();
         Thread t1=new Thread(() ->{
             swimmingPool.handleEntryRequest(swimmer1,SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER);
         });
        Thread t2=new Thread(() ->{
            swimmingPool.handleEntryRequest(swimmer2,SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM);
        });
        try{
            t1.start();
            t2.start();
            t1.join();
            t2.join();
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }

    }
}
