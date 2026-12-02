package kitchen.model;

public class DineInCounter extends Counter {
    public DineInCounter(String[] items, DaySales daySales) {
        super("Dine-in", items, daySales);
    }
    protected int extraCharge() {
        return 20;
    }
}