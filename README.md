# Generische sortierte Liste mit Einkaufsliste

Eine **generische, aufsteigend sortierte, doppelt verkettete Liste** in Java mit eigenem Iterator. Angewendet wird sie auf eine Einkaufsliste aus Lebensmitteln und Getränken, die nach Preis sortiert wird.

Entstanden als **Übung 06** in der Lehrveranstaltung *Objektorientiertes Softwaredesign (OOS)* an der FH Hagenberg, WS 2026/27. Thema der Übung: **geschachtelte Klassen, Enumerationen und Generizität**.

## Worum es geht

In [Übung 02](https://github.com/EricKeplinger/Doubly_Linked_List-Binary_Search_Tree) speicherte die sortierte Liste nur `int`-Werte. Diese Version funktioniert mit jedem Typ, der sich vergleichen lässt:

```java
public class SortedList<T extends Comparable<T>> implements List<T>
```

Die Einschränkung `T extends Comparable<T>` stellt schon beim Kompilieren sicher, dass nur vergleichbare Objekte in die Liste kommen. Die Liste ruft beim Einfügen `compareTo()` auf und muss sonst nichts über ihre Elemente wissen.

## Beispiel

```java
SortedList<Item> list = new SortedList<>();
list.add(new Food("Apple", 1.50, ItemType.PERISHABLE, 0.2));
list.add(new Drink("Milk", 1.20, ItemType.PERISHABLE, 1.0));
list.add(new Drink("Water", 0.80, ItemType.NON_PERISHABLE, 1.5));
list.add(new Drink("Juice", 1.20, ItemType.PERISHABLE, 1.0));

for (Item item : list) {
    IO.println(item);
}
```

Ausgabe, sortiert nach Preis und bei gleichem Preis nach Name:

```
Drink[name=Water, price=0.8, type=NON_PERISHABLE, volume=1.5]
Drink[name=Juice, price=1.2, type=PERISHABLE, volume=1.0]
Drink[name=Milk, price=1.2, type=PERISHABLE, volume=1.0]
Food[name=Apple, price=1.5, type=PERISHABLE, weight=0.2]
```

## Methoden der Liste

| Methode                | Verhalten |
|------------------------|-----------|
| `add(T value)`         | fügt ein Element an der richtigen Stelle ein, die Liste bleibt immer sortiert |
| `get(int index)`       | liefert das Element an der Stelle `index` |
| `remove(int index)`    | entfernt das Element an der Stelle `index` und gibt es zurück |
| `remove(Object obj)`   | entfernt das erste Element, das laut `equals()` gleich ist; liefert `true`, wenn eines entfernt wurde |
| `contains(Object obj)` | prüft mit `equals()`, ob ein gleiches Element enthalten ist |
| `size()`               | liefert die Anzahl der Elemente aus dem Feld `size` |
| `iterator()`           | liefert einen Iterator, der die Liste von vorne nach hinten durchläuft |

`get()` und `remove(int)` werfen bei einem ungültigen Index eine `IndexOutOfBoundsException`, z. B. mit der Meldung `Index: 10, Size: 5`.

## Aufbau

```mermaid
classDiagram
    class Iterable~T~ {
        <<interface>>
        iterator() Iterator~T~
    }
    class List~T~ {
        <<interface>>
        add(T value)
        get(int index) T
        remove(int index) T
        remove(Object obj) boolean
        contains(Object obj) boolean
        size() int
    }
    class SortedList~T~ {
        -Node~T~ head
        -int size
        +iterator() Iterator~T~
        -getNode(int index) Node~T~
        -findNode(Object obj) Node~T~
        -removeNode(Node~T~ p)
    }
    class Node~U~ {
        <<private static>>
        U val
        Node~U~ prev
        Node~U~ next
    }
    class Item {
        <<abstract>>
        -String name
        -double price
        -ItemType type
        +compareTo(Item) int
        +equals(Object) boolean
        +hashCode() int
    }
    class Food {
        -double weight
        +getWeight() double
    }
    class Drink {
        -double volume
        +getVolume() double
    }
    class ItemType {
        <<enumeration>>
        PERISHABLE
        NON_PERISHABLE
    }

    Iterable <|-- List
    List <|.. SortedList
    SortedList *-- Node : geschachtelte Klasse
    Item <|-- Food
    Item <|-- Drink
    Item --> ItemType
```

## Wie es funktioniert

### Sortiertes Einfügen

`add()` läuft vom Anfang der Liste so lange weiter, wie das neue Element größer oder gleich dem aktuellen ist. Davor wird der neue Knoten eingehängt, und die `next`- und `prev`-Zeiger der Nachbarn werden angepasst. Abgedeckt sind die leere Liste sowie das Einfügen am Anfang, in der Mitte und am Ende. Wie in der Angabe vorgesehen gibt es keinen `tail`-Zeiger.

Weil auch bei Gleichheit weitergelaufen wird, landet ein neues Element **hinter** allen gleichwertigen Elementen. Gleichwertige Elemente behalten also die Reihenfolge, in der sie eingefügt wurden.

### Hilfsmethoden statt doppeltem Code

Drei private Hilfsmethoden vermeiden, dass dieselbe Logik mehrfach im Code steht:

| Hilfsmethode   | Aufgabe | verwendet von |
|----------------|---------|---------------|
| `getNode()`    | sucht den Knoten an einem Index und prüft ihn auf Gültigkeit | `get()`, `remove(int)` |
| `findNode()`   | sucht den ersten Knoten, dessen Wert laut `Objects.equals()` gleich ist | `contains()`, `remove(Object)` |
| `removeNode()` | hängt einen Knoten aus und passt `head` und `size` an | beide `remove()`-Methoden |

### Geschachtelte Knotenklasse

Die Knoten sind als `private static class Node<U>` direkt in `SortedList` definiert. Von außen ist die Klasse nicht sichtbar, und wer die Liste verwendet, kommt mit den Knoten nie in Berührung. Durch `static` braucht ein Knoten keine Referenz auf das umgebende `SortedList`-Objekt.

### Iterator

`iterator()` gibt eine **anonyme Klasse** zurück, die das Interface `Iterator<T>` implementiert. Sie merkt sich im Feld `cur` den aktuellen Knoten. `next()` liefert dessen Wert und rückt einen Knoten weiter. Ist das Ende erreicht, wirft `next()` eine `NoSuchElementException`.

Weil `List<T>` von `Iterable<T>` erbt, lässt sich die Liste mit einer foreach-Schleife durchlaufen. Das ist auch effizienter: `get(i)` muss die Liste jedes Mal von vorne bis zur Stelle `i` durchlaufen, beim Iterator geht jeder Schritt nur einen Knoten weiter.

### Einkaufsliste

- **`Item`** ist eine abstrakte Oberklasse mit den privaten, finalen Feldern `name`, `price` und `type` und implementiert `Comparable<Item>`. `compareTo()` vergleicht zuerst den Preis mit `Double.compare()` und bei gleichem Preis den Namen.
- **`equals()`** betrachtet zwei Items als gleich, wenn Preis und Name übereinstimmen. Ob es sich um `Food` oder `Drink` handelt, spielt dabei keine Rolle. Passend dazu ist auch **`hashCode()`** überschrieben, damit gleiche Objekte denselben Hashwert haben.
- **`Food`** und **`Drink`** erben von `Item` und ergänzen das Gewicht bzw. das Volumen.
- **`ItemType`** ist eine Enumeration mit den Werten `PERISHABLE` (verderblich) und `NON_PERISHABLE` (haltbar).

## Projektstruktur

```
classes_enums_generics/
├── src/at/fhooe/sail/oos/ex06/
│   ├── List.java            generisches Listen-Interface
│   ├── SortedList.java      Implementierung mit Knotenklasse und Iterator
│   ├── Item.java
│   ├── Food.java
│   ├── Drink.java
│   ├── ItemType.java
│   └── ShoppingApp.java     Testprogramm
└── Ausgabenprotokoll.pdf    Konsolenausgabe der ShoppingApp
```

## Voraussetzungen

- **JDK 25** oder neuer. `ShoppingApp` nutzt die vereinfachte `main`-Methode ohne `String[] args` und die Klasse `IO`. Beides ist erst ab Java 25 final.
- Keine externen Bibliotheken
- IntelliJ IDEA (empfohlen, die Projektdatei ist enthalten)

## Ausführen

**In IntelliJ IDEA:** Projekt öffnen, `ShoppingApp` öffnen und über den grünen Pfeil neben `main` starten.

**Über die Kommandozeile** (im Projektordner):

```bash
# macOS / Linux
javac -d out $(find src -name "*.java")
java -cp out at.fhooe.sail.oos.ex06.ShoppingApp
```

```powershell
# Windows PowerShell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out at.fhooe.sail.oos.ex06.ShoppingApp
```

## Tests

`ShoppingApp` testet die Liste in neun Schritten:

| Schritt | geprüft wird |
|---------|--------------|
| 1 | leere Liste |
| 2 | sortiertes Einfügen, auch bei gleichem Preis |
| 3 | `size()` |
| 4 | `contains()` mit einem enthaltenen und einem nicht enthaltenen Item |
| 5 | `get()` mit gültigem Index |
| 6 | `get()` mit ungültigem Index, erwartet wird eine `IndexOutOfBoundsException` |
| 7 | `remove(int)` |
| 8 | `remove(Object)`, auch ein zweites Mal für ein bereits entferntes Item |
| 9 | Durchlaufen mit foreach über den Iterator |

Die Konsolenausgabe ist in `Ausgabenprotokoll.pdf` dokumentiert. JUnit-Tests waren für diese Übung optional und sind nicht enthalten.

## Dokumentation

Das Interface `List` und die öffentlichen Methoden von `SortedList` sind mit Javadoc dokumentiert.

## Eigene Arbeit und Vorgaben

Von der Lehrveranstaltung bereitgestellt wurden:
- das Interface `List<T>`
- das Testprogramm `ShoppingApp`
- das Grundgerüst der Methode `iterator()` mit der anonymen Klasse und dem Feld `cur`

Selbst umgesetzt wurden:
- die Klasse `SortedList` mit der geschachtelten Knotenklasse `Node<U>`, allen Listenmethoden und den Hilfsmethoden
- die Erweiterung von `List<T>` um `Iterable<T>` und die Implementierung des Iterators
- die Klassen `Item`, `Food` und `Drink` sowie die Enumeration `ItemType`
- `compareTo()`, `equals()` und `hashCode()` in `Item`
- das Ausgabenprotokoll

## Autor

Eric Keplinger, FH Hagenberg
