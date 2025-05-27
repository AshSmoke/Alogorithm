package CpuSim;

public class CpuLoadSimulator {
    public static void loadSimulator(int targetCpu,int targetLoad,int interval){
        Thread thread=new Thread(()->{
           long busytime=interval*targetLoad/100;
           long idleTime=interval-busytime;
           while (true){
               long start=System.currentTimeMillis();
               while (System.currentTimeMillis()-start<busytime){

               }
               try {
                   Thread.sleep(idleTime);
               }catch (InterruptedException e){
                   e.printStackTrace();
               }
           }
        });
        thread.start();
    }
    public static void main(String[] args) {

    }
}
