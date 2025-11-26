public class MilkPreparation extends Thread {
    @Override
    public void run() {
        System.out.println("Sud kopurdulmeye basladi");
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
