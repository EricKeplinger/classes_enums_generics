package at.fhooe.sail.oos.ex06;

public class Drink extends Item {
    private final double volume;

    public Drink(String name, double price, ItemType type, double volume) {
        super(name, price, type);
        this.volume = volume;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return "Drink[" + super.toString() + ", volume=" + volume + "]";
    }
}
