package at.fhooe.sail.oos.ex06;

/**
 * The {@code List} interface represents a collection of elements. It provides
 * methods to add, get, remove, and check elements in the list.
 *
 * @param <T> the type of elements in this list
 */
public interface List<T> extends Iterable<T>{
	/**
	 * Adds a value to the list.
	 *
	 * @param value the value to be added
	 */
	void add(T value);

	/**
	 * Returns the value at the specified position in the list.
	 *
	 * @param index the index of the value to return
	 * @return the value at the specified position in the list
	 * @throws IndexOutOfBoundsException if the index is out of range
	 */
	T get(int index);

	/**
	 * Removes the value at the specified position in the list.
	 *
	 * @param index the index of the value to be removed
	 * @return the value previously at the specified position
	 * @throws IndexOutOfBoundsException if the index is out of range
	 */
	T remove(int index);

	/**
	 * Removes the first occurrence of the specified element from the list, if it is
	 * present.
	 *
	 * @param obj the element to be removed
	 * @return {@code true} if the list contained the specified element
	 */
	boolean remove(Object obj);

	/**
	 * Returns {@code true} if this list contains the specified element.
	 *
	 * @param obj the element whose presence in this list is to be tested
	 * @return {@code true} if this list contains the specified element
	 */
	boolean contains(Object obj);

	/**
	 * Returns the number of elements in this list.
	 *
	 * @return the number of elements in this list
	 */
	int size();


}