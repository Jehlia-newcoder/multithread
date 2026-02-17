public class Practice2 {
    public static void main(String[] args) {

        Runnable anoRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("THis is Ano. Runnable");
            }
        };

        Runnable really = new Runnable() {
            @Override
            public void run() {
                String name = Thread.currentThread().getName();
                System.out.println(name + " is running");
                try{
                    Thread.sleep(2000);

                }catch(InterruptedException e){
                    System.out.println(e);
                }
                System.out.println(name + " is in stop watch");
            }
        };

        Thread Wonyoung = new Thread("Wonyoung") {
            @Override
            public void run() {
                System.out.println("Lucky-vicky jana ---- " + getName());
            }
        };

        Runnable Luke = new Runnable() {
            @Override
            public void run() {
                System.out.println("*Blondie*");
            }
        };

        Thread mainThread = new Thread(Luke, "JEdi MAster LUke SkYWalKER");
        System.out.println(mainThread.getName());
        mainThread.start();

        Thread anotherThread = new Thread(really, "Run baby run");
        anotherThread.start();

        //Only thread has the getName() method. runnable doesnt have one.
    }
}
