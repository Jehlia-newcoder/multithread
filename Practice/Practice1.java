public class Practice1 {
    public static void main(String[] args) {


        Thread runIt = new Thread(new DoitOne());
        runIt.start();

        IhaveOne ihave = new IhaveOne();
        ihave.start();

        Thread aespa = new Thread(){
          @Override
          public void run(){
              System.out.println("I'm the drama~");
              System.out.println("AeSpA");
          }
        };

        aespa.start();

        //So i cant use thread. its not advisable because thread is a stove and runnable is the pan. its where you cook. you dont
        //create new stove everytime you cook. you use new pan or clean pan. runnable contains the task or the logic while
        //thread is what executes it.
        //so you create a class that extends Runnable . In the main class you parse that classs in new Thread object.


    }

}
