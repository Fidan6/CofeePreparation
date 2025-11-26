//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MilkPreparation milk = new MilkPreparation();
        CoffeeShotPreparation coffee = new CoffeeShotPreparation();
        CupPreparation cup = new CupPreparation();

        milk.start();
        coffee.start();
        cup.start();

        try {
            milk.join();
            coffee.join();
            cup.join();
        } catch (InterruptedException e) {
            e.printStackTrace();

        }
        System.out.println("Latte hazirdir");
    }
}