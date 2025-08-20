import java.util.*;

/**
 * Utility class providing optimized binary search methods for finding the first and last
 * occurrences of elements in sorted lists. These methods are essential for efficient
 * range-based searching in autocomplete implementations.
 * 
 * Both firstIndex and lastIndex methods guarantee O(log n) performance, making them
 * suitable for large datasets where performance is critical.
 */
public class BinarySearchLibrary {

	/**
	 * Slow implementation of firstIndex that uses the standard Collections.binarySearch
	 * followed by linear search backwards. This method is provided for comparison and
	 * testing purposes, but should not be used in production code due to O(n) worst-case
	 * performance when many equal elements exist.
	 *
	 * @param list   The sorted list to search in
	 * @param target The target element to find
	 * @param comp   The comparator used for ordering elements
	 * @return The smallest index k where comp.compare(list.get(k), target) == 0, or -1 if not found
	 */
	public static <T> int firstIndexSlow(List<T> list,
			T target, Comparator<T> comp) {
		int index = Collections.binarySearch(list, target, comp);

		if (index < 0)
			return index;

		while (0 <= index && comp.compare(list.get(index), target) == 0) {
			index -= 1;
		}
		return index + 1;
	}

	/**
	 * Efficiently finds the first (smallest index) occurrence of the target element
	 * in the sorted list. This method uses a carefully crafted binary search algorithm
	 * that maintains a loop invariant to ensure correctness while achieving O(log n) performance.
	 * 
	 * The method guarantees to make at most ceiling(1 + log(list.size())) comparisons,
	 * making it suitable for performance-critical applications.
	 *
	 * @param list   The sorted list to search in
	 * @param target The target element to find
	 * @param comp   The comparator used for ordering elements
	 * @return The smallest index k where comp.compare(list.get(k), target) == 0, or -1 if not found
	 */
	public static <T> int firstIndex(List<T> list, T target, Comparator<T> comp) {
	
		int low = -1;
		int high = list.size()-1;
		
		// Loop invariant: (low,high] contains target if it exists
		if(list.size() == 0){
			return -1;
		}
		while(low+1 != high){
			int mid = (high-low)/2 + low;
			if(comp.compare(list.get(mid),target) < 0){
				low = mid;  // Target is in (mid,high]
			} else{ // list[mid] >= target
				high = mid; // Target is in (low,mid]
			}
		}
		// At this point: (high-1,high] contains the only possible index
		if(high < 0 || high >= list.size()){
			return -1;
		}
		if(comp.compare(list.get(high),target) == 0){
			return high;
		}
		return -1;
	}

	/**
	 * Efficiently finds the last (largest index) occurrence of the target element
	 * in the sorted list. This method uses a binary search algorithm similar to firstIndex
	 * but maintains a different loop invariant [low,high) to find the rightmost occurrence.
	 * 
	 * The method guarantees to make at most ceiling(1 + log(list.size())) comparisons,
	 * making it suitable for performance-critical applications.
	 *
	 * @param list   The sorted list to search in
	 * @param target The target element to find
	 * @param comp   The comparator used for ordering elements
	 * @return The largest index i where comp.compare(list.get(i), target) == 0, or -1 if not found
	 */
	public static <T> int lastIndex(List<T> list, T target, Comparator<T> comp) {

		int low = 0;
		int high = list.size(); // Invariant: lastIndex lies in [low,high)
		if(list.size() == 0){
			return -1;
		}
		while(low+1 != high){ // Continue until interval contains exactly one element
			int mid = (high+low)/2;
			if(comp.compare(list.get(mid), target) > 0){ // mid is after target
				high = mid; // Target is in [low,mid)
			} else{ // mid is either target or before target
				low = mid; // Target is in [mid,high)
			}
			
		}
		// At this point, low holds the potential lastIndex
		if(low < 0 || low >= list.size()){
			return -1;
		}
		if(comp.compare(list.get(low),target) == 0){
			return low;
		}

		return -1;
	}

}
