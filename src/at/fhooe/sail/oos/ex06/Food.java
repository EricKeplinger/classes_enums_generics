package at.fhooe.sail.oos.ex06;

public class Food extends Item {
    private final double weight;

    public Food(String name, double price, ItemType type, double weight) {
        super(name, price, type);   // Felder der Oberklasse setzen
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Food[" + super.toString() + ", weight=" + weight + "]";
    }
}