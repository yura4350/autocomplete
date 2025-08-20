import java.util.Comparator;

/**
 * A decorator class that wraps a comparator to track the number of comparison
 * operations performed. This is useful for performance analysis and benchmarking,
 * allowing developers to measure the efficiency of algorithms that use comparators.
 * 
 * The class implements the decorator pattern, forwarding all comparison calls to
 * the wrapped comparator while maintaining a count of operations performed.
 * 
 * @param <E> The type of elements being compared
 */
public class CountedComparator<E extends Comparable<E>> implements Comparator<E> {
	private Comparator<E> myComparator;
	private int myCount;
	
	/**
	 * Constructs a CountedComparator with the natural ordering comparator.
	 * This is useful when you want to count comparisons using the default
	 * comparison behavior for comparable objects.
	 */
	public CountedComparator(){
		myComparator = Comparator.naturalOrder();
	}
	
	/**
	 * Constructs a CountedComparator that wraps the specified comparator.
	 * All comparison operations will be delegated to the wrapped comparator
	 * while maintaining a count of operations performed.
	 * 
	 * @param comp The comparator to wrap and monitor
	 */
	public CountedComparator(Comparator<E> comp) {
		myComparator = comp;
	}
	
	/**
	 * Performs the comparison using the wrapped comparator and increments
	 * the internal counter. This method delegates the actual comparison
	 * to the wrapped comparator while maintaining performance statistics.
	 * 
	 * @param o1 The first object to compare
	 * @param o2 The second object to compare
	 * @return The result of the comparison from the wrapped comparator
	 */
	@Override
	public int compare(E o1, E o2) {
		myCount++;
		return myComparator.compare(o1,o2);
	}
	
	/**
	 * Returns the total number of comparison operations performed since
	 * the last reset or since construction.
	 * 
	 * @return The count of comparison operations
	 */
	public int getCount() {
		return myCount;
	}
	
	/**
	 * Resets the internal counter to zero. This is useful for starting
	 * a new measurement period or for comparing different algorithms
	 * with the same comparator instance.
	 */
	public void reset() {
		myCount = 0;
	}
	
}
