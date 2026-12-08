package at.fhooe.sail.oos.ex06;
import java.util.Objects;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * The {@code List} interface represents a collection of elements. It provides
 * methods to add, get, remove, and check elements in the list.
 *
 * @param <T> the type of elements in this list
 */
public class SortedList<T extends Comparable<T>> implements List<T> {
    private Node<T> head;
    private int size;


    private static class Node<U>{
        U val;
        Node<U> prev;
        Node<U> next;

        Node(U x){
            val = x;
        }
    }

    /**
     * Adds a value to the list.
     *
     * @param value the value to be added
     */
    public void add(T value){
        Node<T> p = head, prev = null;

        // find the position to insert the new node
        while (p != null && value.compareTo(p.val) >= 0) {
            prev = p;
            p = p.next;
        }

        // at this point, prev is the last node with value less than value (or null if value is the smallest)
        Node<T> n = new Node<>(value);
        n.next = p;
        if (prev == null) { // inserting at the head
            head = n;
            n.prev = prev;
        } else{
            prev.next = n;
            n.prev = prev;
        }

        if(p != null){ // inserting after prev
            p.prev = n;
        }

        size++;
    }

    /**
     * Returns the value at the specified position in the list.
     *
     * @param index the index of the value to return
     * @return the value at the specified position in the list
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public T get(int index){
        Node<T> p = getNode(index);
        return p.val;
    }

    /**
     * Removes the value at the specified position in the list.
     *
     * @param index the index of the value to be removed
     * @return the value previously at the specified position
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public T remove(int index){
        Node<T> p = getNode(index);
        removeNode(p);
        return p.val;
    }

    /**
     * Removes the first occurrence of the specified element from the list, if it is
     * present.
     *
     * @param obj the element to be removed
     * @return {@code true} if the list contained the specified element
     */
    public boolean remove(Object obj){
        Node<T> p = findNode(obj);
        if(p != null){
            removeNode(p);
            return true;
        }
        return false;

    }

    /**
     * Returns {@code true} if this list contains the specified element.
     *
     * @param obj the element whose presence in this list is to be tested
     * @return {@code true} if this list contains the specified element
     */
    public boolean contains(Object obj){
        if(findNode(obj) != null){
            return true;
        }
        return false;
    }

    /**
     * Returns the number of elements in this list.
     *
     * @return the number of elements in this list
     */
    public int size(){
        return size;
    }

    @Override
    public String toString() {

        return toString(head);
    }

    private String toString(Node<T> p){
        if(p == null){
            return "";
        } else{
            return p.val + " " + toString(p.next);
        }

    }

    private Node<T> getNode(int index) throws IndexOutOfBoundsException{
        if(index < size && index >= 0){
            Node<T> p = head;
            for(int i = 0; i < index; i++){
                p = p.next;
            }
            return p;
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    private Node<T> findNode(Object obj) {
        Node<T> p = head;
        while(p != null){
            if(!Objects.equals(obj, p.val)){
                p = p.next;
            } else {
                return p;
            }
        }
        return null;
    }

    private void removeNode(Node<T> p){
        Node<T> prev = p.prev;
        Node<T> next = p.next;
        if(prev != null){
            prev.next = p.next;
        } else{
            head = p.next;
        }
        if(next != null){
            next.prev = p.prev;
        }
        size--;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> cur = head;

            @Override
            public boolean hasNext() {
                return cur != null;
            }

            @Override
            public T next() {
                if(!hasNext()){
                    throw new NoSuchElementException();
                }
                Node<T> p = cur;
                cur = cur.next;
                return p.val;
            }
        };
    }



}
