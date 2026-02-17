
public class BigProject1{
    public static void main(String[] args) {


        Runnable working = new Runnable() {
            @Override
            public void run() {
                try{
                    System.out.println("User is working...");
                    Thread.sleep(9000);
                    System.out.println("User finished working.");
                } catch (Exception e) {
                    System.out.println("Thread interrupted");
                    return;
                }

            }
        };


        Runnable backupSave = new Runnable() {
            @Override
            public void run() {
                while(true){
                    try{
                        Thread.sleep(2000);
                        System.out.println("Auto-backup running...");
                    } catch (InterruptedException e) {
                        System.out.println("Auto-backup stopped.");
                        return;
                    }
                }
            }
        };

        Runnable manualSave = new Runnable() {
            @Override
            public void run() {
                try{
                    System.out.println("Saving important file...");
                    Thread.sleep(5000);
                    System.out.println("Saving completed.");
                } catch (Exception e) {
                    System.out.println("Thread interrupted");
                    return;
                }
            }
        };

        Thread thread1 = new Thread(working);
        Thread thread3 = new Thread(manualSave);
        Thread thread2 = new Thread(backupSave);

        thread2.setDaemon(true);
        thread2.start();

        thread1.start();
        try{
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Working Thread interrupted.");
        }

        thread3.start();
        try{
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Saving Thread interrupted");
            return;
        }

        System.out.println("Main is Finished");


    }
}
