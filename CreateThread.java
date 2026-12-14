
public class CreateThread extends Thread{
    public void run(){
        System.out.println("My Thread is running");
    }

    public static void main(String[] args) {
        CreateThread ct=new CreateThread();
        ct.start();
    }
}

