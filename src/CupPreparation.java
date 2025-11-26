public class CupPreparation extends Thread{
    @Override
    public void run() {
        System.out.println("Fincan ve sous hazirlanmaga basladi");
        try {
            Thread.sleep(1000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Fincan ve sous hazirlandi");
    }
}
