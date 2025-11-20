package lambda;

public class RunnableLambdaExample {

    public static void main(String[] args) {

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside Runnable 1");
            }
        };
         new Thread(runnable).start();

         //  another way

         new Thread(new Runnable(){
            @Override
            public void run(){
                System.out.println("Inside Runnable 2");
            }
        }).start();

        // () -> {}

        Runnable runnableLambda  = () ->{
            System.out.println("Inside Runnable Lambda 1");
        };
        new Thread(runnableLambda).start();

        //   simpler way
        Runnable runnableLambda1 = () -> System.out.println("Inside Runnable Lambda 2");

        new Thread(runnableLambda1).start();

        // with multiple statements

        Runnable runnableLambda2 = () -> {
            System.out.println("Inside Runnable Lambda 3");
            System.out.println("Inside Runnable Lambda 4");
            System.out.println("Inside Runnable Lambda 5");
        };
         new Thread(runnableLambda2).start();

        // another way

         new Thread(() -> System.out.println("Inside Runnable Lambda 6")).start();

    }
}

