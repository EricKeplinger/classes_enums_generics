package at.fhooe.sail.oos.ex06;
import java.util.Objects;

public abstract class Item implements Comparable<Item> {
    private final String name;
    private final double price;
    private final ItemType type;

    protected Item(String name, double price, ItemType type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public ItemType getType() {
        return type;
    }

    /** Vergleich zuerst nach Preis, bei gleichem Preis nach Name. */
    @Override
    public int compareTo(Item other) {
        int c = Double.compare(price, other.price);
        if (c != 0) {
            return c;
        }
        return name.compareTo(other.name);
    }

    /** Zwei Items sind gleich, wenn Preis und Name gleich sind. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Item other)) {   // prüft den Typ und castet gleichzeitig
            return false;
        }
        return Double.compare(price, other.price) == 0 && name.equals(other.name);
    }

    /** Wer equals überschreibt, muss auch hashCode passend überschreiben. */
    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }

    @Override
    public String toString() {
        return "name=" + name + ", price=" + price + ", type=" + type;
    }
}
