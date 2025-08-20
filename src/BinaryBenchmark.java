import java.util.*;

/**
 * Specialized benchmarking tool for testing binary search implementations and
 * comparing their performance characteristics. This class focuses on measuring
 * the efficiency of different binary search approaches and their comparison counts.
 * 
 * The benchmark is particularly useful for validating that binary search implementations
 * meet the required performance bounds and for understanding the trade-offs between
 * different search strategies.
 */
public class BinaryBenchmark {
	private static String[] ourStrings = {
        "apple", "banana", "cherry", "lemon",
        "mango", "orange", "papaya", "quince",
        "strawberry", "watermelon"
    };
    private static Random ourRandom = new Random();

    /**
     * Creates a test list with repeated elements to test binary search performance
     * on lists with many duplicate values. This is useful for testing the efficiency
     * of firstIndex and lastIndex methods.
     * 
     * @param n The number of times each string should be repeated
     * @return ArrayList containing the test data
     */
    public ArrayList<String> createList(int n) {
        ArrayList<String> list = new ArrayList<>();
        for(String str : ourStrings) {
            for(int j=0; j < n; j++){
                list.add(str);
            }
        }
        return list;
    }

    /**
     * Standard binary search using Java's Collections.binarySearch method.
     * This method serves as a baseline for comparison with custom implementations.
     * 
     * @param list The sorted list to search in
     * @param target The target string to find
     * @param comp The comparator for ordering
     * @return Index of the target, or negative value if not found
     */
	public int standard(List<String> list, String target,Comparator<String> comp){
        int index = Collections.binarySearch(list, target,comp);
        return index;
    }

    /**
     * Naive approach to finding the first k elements by sorting the entire list.
     * This method is included for comparison with more efficient priority queue approaches.
     * 
     * @param list The list to process
     * @param k The number of elements to return
     * @return List containing the first k elements
     */
	public List<String> naiveFirstK(List<String> list, int k){
		Collections.sort(list);
		return new ArrayList<String>(list.subList(0, k));
	}
	
	/**
	 * Efficient approach using a priority queue to find the first k elements.
	 * This method maintains only k elements in memory, making it more efficient
	 * for large lists when k is small.
	 * 
	 * @param list The list to process
	 * @param k The number of elements to return
	 * @return List containing the first k elements
	 */
	public List<String> pqFirstK(List<String> list, int k) {
		PriorityQueue<String> pq = new PriorityQueue<>();
		for(String s : list) {
		    pq.add(s);
			if (pq.size() > k) {
				pq.remove();
			}
		}
		LinkedList<String> ret = new LinkedList<>();
		for(int j=0; j < k; j++) {
			ret.addFirst(pq.remove());
		}
		return ret;
	}

    /**
     * Basic binary search implementation for comparison purposes.
     * This method demonstrates the standard binary search algorithm.
     * 
     * @param list The sorted list to search in
     * @param target The target string to find
     * @param comp The comparator for ordering
     * @return Index of the target, or -1 if not found
     */
	public int bsearch(List<String> list, String target, Comparator<String> comp){
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = (high-low)/2 + low; // (low+high)/2
            int value = comp.compare(target,list.get(mid));
            if (value < 0) {
                high = mid-1;
            }
            else if (value > 0) {
                low = mid + 1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }

    /**
     * Optimized binary search implementation that finds the first occurrence
     * of the target element. This method uses the loop invariant approach
     * to ensure O(log n) performance even with many duplicate elements.
     * 
     * @param list The sorted list to search in
     * @param target The target string to find
     * @param comp The comparator for ordering
     * @return Index of the first occurrence of target, or -1 if not found
     */
	public int firstMatch(List<String> list, String target, Comparator<String> comp) {
        int low = -1;
        int high = list.size()-1;
        while (low+1 != high) {
            int mid = (high-low)/2 + low;
            int value = comp.compare(target,list.get(mid));
            if (value <= 0) {
                high = mid;
            }
            else {
                low = mid;
            }
        }
        if (high < 0 || high >= list.size()){
            return -1;
        }
        if (list.get(high).compareTo(target) == 0){
            return high;
        }
        return -1;
	}
	
	/**
	 * Runs the benchmark suite and reports performance metrics for different
	 * list sizes. This method compares the performance of different binary
	 * search implementations and reports comparison counts.
	 */
	public void results() {
		String target = "apple";
		CountedComparator<String> comp = new CountedComparator<>();
        System.out.printf("\tsize\tsdex\tscomps\tfdex\tfcomps\n");
        for(int k = 10; k <= 20; k++) {
			int size = 1 << k;						
			ArrayList<String> list = createList(size);
			
            /** 
            comp.reset();
			int sdex = standard(list,target,comp);
			int scomp = comp.getCount();
			comp.reset();
			int bdex = bsearch(list, target, comp);
			int bcomp = comp.getCount();
            **/
            int slowdex = BinarySearchLibrary.firstIndexSlow(list,target,comp);
            int slowcount = comp.getCount();
			comp.reset();
			int fdex = firstMatch(list, target, comp);
			int fcomp = comp.getCount();
			System.out.printf("%8d\t%d\t%d\t%d\t%d\n",
							  size,slowdex,slowcount,fdex,fcomp);
		}
	}
	public static void main(String[] args) {
		BinaryBenchmark bbm = new BinaryBenchmark();
		bbm.results();
	}
}
