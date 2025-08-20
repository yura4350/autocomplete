import java.util.*;

/**
 * A simple autocomplete implementation that uses linear search through all terms
 * to find matches. This approach is straightforward but may not be optimal for
 * large datasets, as it examines every term for each query.
 * 
 * Time Complexity: O(N + M log k) where N is total terms, M is matching terms, k is result count
 * Space Complexity: O(1) additional space beyond storing the terms
 */
public class BruteAutocomplete implements Autocompletor {

	protected Term[] myTerms;
	protected int mySize;

	/**
	 * Constructs a new BruteAutocomplete instance with the specified terms and weights.
	 * The terms array and weights array must have the same length, and all weights
	 * must be non-negative. Duplicate terms are not allowed.
	 * 
	 * @param terms Array of word strings to create terms from
	 * @param weights Corresponding weights for each term
	 * @throws NullPointerException if either parameter is null
	 * @throws IllegalArgumentException if arrays have different lengths
	 * @throws IllegalArgumentException if any weight is negative
	 * @throws IllegalArgumentException if any terms are duplicate
	 */
	public BruteAutocomplete(String[] terms, double[] weights) {

		if (terms == null || weights == null) {
			throw new NullPointerException("One or more arguments null");
		}

		if (terms.length != weights.length) {
			throw new IllegalArgumentException("terms and weights are not the same length");
		}
		initialize(terms,weights);
	}

	/**
	 * Finds the top k matching terms for the given prefix using a priority queue approach.
	 * This method scans through all terms and maintains a min-heap of the k highest-weight
	 * matches found so far.
	 * 
	 * @param prefix The string prefix to search for
	 * @param k The maximum number of results to return
	 * @return List of top k matching terms sorted by weight (highest first)
	 */
	@Override
	public List<Term> topMatches(String prefix, int k) {
		if (k < 0) {
			throw new IllegalArgumentException("Illegal value of k:"+k);
		}
		
		// Maintain priority queue of size k for efficient top-k selection
		PriorityQueue<Term> pq = 
				new PriorityQueue<>(Comparator.comparing(Term::getWeight));
		for (Term t : myTerms) {
			if (!t.getWord().startsWith(prefix)) {
				continue; // Skip terms that don't begin with the prefix
			}
			
			if (pq.size() < k) {
				pq.add(t);
			} else if (pq.peek().getWeight() < t.getWeight()) {
				pq.remove(); // Remove lowest weight term
				pq.add(t);   // Add higher weight term
			}
			
		}
		// After the loop, pq contains at most k terms with the highest weights
		// Since pq is a min-heap, the lightest term is at the top

		int numResults = Math.min(k, pq.size());
		LinkedList<Term> ret = new LinkedList<>();
		for (int i = 0; i < numResults; i++) {
			ret.addFirst(pq.remove()); // Build result list in descending weight order
		}
		return ret;
	}

	/**
	 * Alternative implementation that finds all matches first, then sorts and returns top k.
	 * This approach is simpler but less efficient for large numbers of matches.
	 * 
	 * @param prefix The string prefix to search for
	 * @param k The maximum number of results to return
	 * @return List of top k matching terms sorted by weight (highest first)
	 */
	public List<Term> topSort(String prefix, int k){
		ArrayList<Term> list = new ArrayList<>();
		for(Term t : myTerms) {
			if (t.getWord().startsWith(prefix)) {
				list.add(t);
			}
		}
		Collections.sort(list,Comparator.comparing(Term::getWeight)
				                        .reversed());
		return list.subList(0,Math.min(list.size(),k));
	}

	/**
	 * Initializes the autocomplete data structure by creating Term objects from
	 * the input arrays and performing validation checks.
	 * 
	 * @param terms Array of word strings
	 * @param weights Corresponding weights for each term
	 */
	@Override
	public void initialize(String[] terms, double[] weights) {
		myTerms = new Term[terms.length];

		HashSet<String> words = new HashSet<>();

		for (int i = 0; i < terms.length; i++) {
			words.add(terms[i]);
			myTerms[i] = new Term(terms[i], weights[i]);
			if (weights[i] < 0) {
				throw new IllegalArgumentException("Negative weight "+ weights[i]);
			}
		}
		if (words.size() != terms.length) {
			throw new IllegalArgumentException("Duplicate input terms");
		}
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
