public class CoffeeShotPreparation extends Thread {
    @Override
    public void run() {
        System.out.println("Espresso shot hazirlanmaga basladi");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("ESpresso shot hazirlandi");
    }
}
