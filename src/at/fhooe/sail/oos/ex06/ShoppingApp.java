package at.fhooe.sail.oos.ex06;

/**
 * The {@code ShoppingApp} class is the entry point for the shopping test
 * application. It demonstrates the usage of the {@code SortedList} class with
 * {@code Item} objects.
 */
public class ShoppingApp {
    static void main() {
        SortedList<Item> shoppingList = new SortedList<>();

        // 1) Test empty list
        IO.println("1) Initialzustand:");
        IO.println("Size: " + shoppingList.size());
        print(shoppingList);

        // 2) Adding elements (test sorting)
        IO.println("2) Hinzufügen von Items:");
        shoppingList.add(new Food("Apple", 1.50, ItemType.PERISHABLE, 0.2));
        shoppingList.add(new Drink("Milk", 1.20, ItemType.PERISHABLE, 1.0));
        shoppingList.add(new Food("Bread", 2.00, ItemType.PERISHABLE, 0.5));
        shoppingList.add(new Drink("Water", 0.80, ItemType.NON_PERISHABLE, 1.5));
        shoppingList.add(new Drink("Juice", 1.20, ItemType.PERISHABLE, 1.0));

        IO.println("Erwartete Sortierung: Preis aufsteigend, dann Name aufsteigend");
        print(shoppingList);

        // 3) Test size()
        IO.println("3) Test von size():");
        IO.println("Size sollte 5 sein -> " + shoppingList.size());
        IO.println();

        // 4) Test contains()
        IO.println("4) Test von contains():");
        Item milk = new Drink("Milk", 1.20, ItemType.PERISHABLE, 1.0);
        Item cola = new Drink("Cola", 1.50, ItemType.NON_PERISHABLE, 0.5);

        IO.println("Contains Milk? " + shoppingList.contains(milk));
        IO.println("Contains Cola? " + shoppingList.contains(cola));
        IO.println();

        // 5) Test get(index)
        IO.println("5) Test von get(index):");
        IO.println("Element an Index 0: " + shoppingList.get(0));
        IO.println("Element an Index 2: " + shoppingList.get(2));
        IO.println();

        // 6) Test invalid index
        IO.println("6) Test von get(index) mit Fehler:");
        try {
            shoppingList.get(10);
        } catch (IndexOutOfBoundsException e) {
            IO.println("Erwartete Exception: " + e.getMessage());
        }
        IO.println();

        // 7) Test remove(index)
        IO.println("7) Test von remove(index):");
        IO.println("Entfernt: " + shoppingList.remove(0));
        IO.println("Size danach: " + shoppingList.size());
        print(shoppingList);

        // 8) Test remove(object)
        IO.println("8) Test von remove(object):");
        IO.println("Remove Milk: " + shoppingList.remove(milk));
        IO.println("Remove Milk erneut (false erwartet): " + shoppingList.remove(milk));
        print(shoppingList);

        // 9) Test iterator (foreach)
        IO.println("9) Test von Iterator (foreach):");
        for (Item item : shoppingList) {
            IO.println("-> " + item);
        }


    }

    private static <T extends Comparable<T>> void print(SortedList<T> list) {
        if (list.size() == 0) {
            IO.println("(Liste leer)");
        }
        for (T element : list) {
            IO.println(element);
        }
        IO.println();
    }
}