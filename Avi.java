class Counter{
    private int count=0;
    public int getCount(){
        return count;
    }
    public synchronized void increment(){
        count++;
        System.out.println( Thread.currentThread().getName()+ "count :" + count);
    }
}


public class Avi {
    public static void main(String[] args) throws InterruptedException {
      Counter counter=new Counter();
      Thread t1=new Thread(()->{
        for(int i=0;i<5;i++){
            counter.increment();
        }
      });
       Thread t2=new Thread(()->{
        for(int i=0;i<5;i++){
            counter.increment();
        }
      });
      t1.start();
      t2.start();
      t1.join();
      t2.join();
      System.out.println(counter.getCount());

    }
}
