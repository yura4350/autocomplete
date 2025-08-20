import java.util.*;

/**
 * An efficient autocomplete implementation that uses binary search on a sorted array
 * of Term objects to achieve O(log N + M log k) performance. This implementation
 * is particularly effective for large datasets where search efficiency is critical.
 * 
 * The class maintains terms in lexicographic order and uses binary search to quickly
 * locate the range of matching terms, then applies a priority queue to find the top k
 * results efficiently.
 */
public class BinarySearchAutocomplete implements Autocompletor {

	private Term[] myTerms;
	private int mySize;

	/**
	 * Constructs a new BinarySearchAutocomplete instance with the specified terms and weights.
	 * The terms are automatically sorted lexicographically during initialization to enable
	 * efficient binary search operations.
	 * 
	 * @param terms Array of word strings to create terms from
	 * @param weights Corresponding weights for each term
	 * @throws NullPointerException if either argument is null
	 */
	public BinarySearchAutocomplete(String[] terms, double[] weights) {
		if (terms == null || weights == null) {
			throw new NullPointerException("One or more arguments null");
		}

		initialize(terms,weights);
	}

	/**
	 * Uses binary search to find the index of the first Term in the array that matches
	 * the given key according to the specified comparator. This method leverages the
	 * BinarySearchLibrary.firstIndex method to achieve O(log n) performance.
	 * 
	 * @param a The sorted array of Terms to search in
	 * @param key The key Term to search for
	 * @param comparator The comparator used to determine equivalence
	 * @return The first index i where comparator considers a[i] and key as equal, or -1 if not found
	 */
	public static int firstIndexOf(Term[] a, Term key, Comparator<Term> comparator) {
		int index = BinarySearchLibrary.firstIndex(Arrays.asList(a), key, comparator);
		return index;
	}

	/**
	 * Similar to firstIndexOf, but finds the index of the last Term that matches
	 * the given key. This method is essential for determining the complete range
	 * of matching terms for a given prefix.
	 * 
	 * @param a The sorted array of Terms to search in
	 * @param key The key Term to search for
	 * @param comparator The comparator used to determine equivalence
	 * @return The last index i where comparator considers a[i] and key as equal, or -1 if not found
	 */
	public static int lastIndexOf(Term[] a, Term key, Comparator<Term> comparator) {
		int index = BinarySearchLibrary.lastIndex(Arrays.asList(a), key, comparator);
		return index;
	}

	/**
	 * Finds and returns the top k matching terms for the given prefix, sorted in
	 * descending order by weight. This method demonstrates the efficiency of combining
	 * binary search with priority queue operations.
	 * 
	 * The algorithm first uses binary search to find the range of matching terms,
	 * then processes that range with a priority queue to efficiently select the top k
	 * results without sorting the entire matching set.
	 * 
	 * @param prefix The string prefix to search for
	 * @param k The maximum number of results to return
	 * @return List of top k matching terms sorted by weight (highest first), or empty list if no matches
	 * @throws NullPointerException if prefix is null
	 */
	
	@Override
	public List<Term> topMatches(String prefix, int k) {
		if (k < 0) {
			throw new IllegalArgumentException("cooked value of k:"+k);
		}
		
		Term dummy = new Term(prefix,0);
		PrefixComparator comp = PrefixComparator.getComparator(prefix.length());
		int first = firstIndexOf(myTerms, dummy, comp);
		int last = lastIndexOf(myTerms, dummy, comp);

		if (first == -1  || k == 0) {               // prefix not found
			return new ArrayList<>();
		}
		PriorityQueue<Term> pq = new PriorityQueue<>(Comparator.comparing(Term::getWeight));
		
		for(int i = first; i <= last; i++){
			Term t = myTerms[i];
			if(!t.getWord().startsWith(prefix)){
				continue;
			}
			if(pq.size() < k){
				pq.add(t);
			}else{
				if(pq.peek().getWeight() < t.getWeight()){
					pq.remove();
					pq.add(t);
				}
			}
		}
		int numResults = Math.min(k, pq.size());
		LinkedList<Term> terms = new LinkedList<>();
		for (int i = 0; i < numResults; i++) {
			terms.addFirst(pq.remove());
		}
		return terms;
	
	}

	/**
	 * Initializes the autocomplete data structure by creating Term objects and sorting
	 * them lexicographically. The sorting is essential for binary search to work correctly.
	 * 
	 * @param terms Array of word strings
	 * @param weights Corresponding weights for each term
	 */
	@Override
	public void initialize(String[] terms, double[] weights) {
		myTerms = new Term[terms.length];
		
		for (int i = 0; i < terms.length; i++) {
			myTerms[i] = new Term(terms[i], weights[i]);
		}
		
		Arrays.sort(myTerms);
	}
	
	/**
	 * Calculates the total memory usage in bytes for this autocomplete implementation.
	 * The calculation includes the memory used by all Term objects and their string content.
	 * 
	 * @return Total memory usage in bytes
	 */
	@Override
	public int sizeInBytes() {
		if (mySize == 0) {
			
			for(Term t : myTerms) {
			    mySize += BYTES_PER_DOUBLE + 
			    		  BYTES_PER_CHAR*t.getWord().length();	
			}
		}
		return mySize;
	}
}
