import java.util.*;

/**
 * A high-performance autocomplete implementation that trades memory for speed by
 * pre-computing all possible prefixes up to a maximum length. This approach provides
 * O(1) lookup time for topMatches, making it ideal for real-time applications where
 * response speed is critical.
 * 
 * The implementation maintains a HashMap where each key is a prefix string and each
 * value is a weight-sorted list of matching terms. While this requires more memory
 * than other implementations, it delivers the fastest possible response times.
 * 
 * Time Complexity: O(1) for topMatches, O(N × P) for initialization
 * Space Complexity: O(N × P) where N is number of terms, P is max prefix length
 */
public class HashListAutocomplete implements Autocompletor {
    // HashList: key = prefix, value = weighted-sorted list of Term objects
    private static final int MAX_PREFIX = 10;
    private Map<String,List<Term>> myMap;
    private int mySize;

    /**
     * Constructs a new HashListAutocomplete instance with the specified terms and weights.
     * The constructor validates input parameters and initializes the prefix-based data structure.
     * 
     * @param terms Array of word strings to create terms from
     * @param weights Corresponding weights for each term
     * @throws NullPointerException if either argument is null
     * @throws IllegalArgumentException if arrays have different lengths
     */
    public HashListAutocomplete(String[] terms, double[] weights) {
        if(terms == null || weights == null){
			throw new NullPointerException("One or more arguments null");
		}
        if (terms.length != weights.length) {
			throw new IllegalArgumentException("terms and weights are not the same length");
		}
		
		initialize(terms,weights);
    }

    /**
     * Retrieves the top k matching terms for the given prefix in O(1) time.
     * This method demonstrates the efficiency of pre-computed prefix lookups.
     * 
     * If the prefix is longer than MAX_PREFIX, it is truncated to that length.
     * The method returns an empty list if no matches are found for the prefix.
     * 
     * @param prefix The string prefix to search for
     * @param k The maximum number of results to return
     * @return List of top k matching terms sorted by weight (highest first), or empty list if no matches
     */
    @Override
    public List<Term> topMatches(String prefix, int k) {
        
        if (k == 0){
            return new ArrayList<Term>();
        }

        // Truncate prefix if it exceeds the maximum supported length
        if (prefix.length() > MAX_PREFIX){
            prefix = prefix.substring(0, MAX_PREFIX);
        }
        
        // Look up the prefix in the pre-computed map
        if (myMap.containsKey(prefix)){
            List<Term> all = myMap.get(prefix);
            List<Term> list = all.subList(0, Math.min(k, all.size()));
            return list;
        }

        return new ArrayList<>();
    }

    /**
     * Initializes the autocomplete data structure by pre-computing all possible prefixes
     * for each term and storing them in a HashMap. Each prefix maps to a weight-sorted
     * list of matching terms.
     * 
     * This initialization process is more expensive than other implementations but enables
     * extremely fast query responses. The method also tracks memory usage for accurate
     * sizeInBytes reporting.
     * 
     * @param terms Array of word strings
     * @param weights Corresponding weights for each term
     */
    @Override
    public void initialize(String[] terms, double[] weights) {
        myMap = new HashMap<>();
        for (int i = 0; i < terms.length; i++){
            // Generate all prefixes for this term up to MAX_PREFIX length
            for(int prefixLen = 0; prefixLen <= Math.min(MAX_PREFIX, terms[i].length()); prefixLen++){
                String prefix = terms[i].substring(0, prefixLen);
                if(!myMap.containsKey(prefix)){
                    myMap.put(prefix, new ArrayList<Term>());
                    mySize += BYTES_PER_CHAR * prefixLen;
                }
                myMap.get(prefix).add(new Term(terms[i],weights[i]));
            }
            // Track memory usage for the term itself
            mySize += BYTES_PER_CHAR * terms[i].length();
            mySize += BYTES_PER_DOUBLE;
        }
        // Sort every value list by weight in descending order for efficient top-k retrieval
        for(String prefix : myMap.keySet()){
            Collections.sort(myMap.get(prefix), Comparator.comparing(Term::getWeight).reversed());
        }
    }

    /**
     * Returns the estimated memory usage in bytes for this autocomplete implementation.
     * The calculation includes all stored prefixes, terms, and their associated data.
     * 
     * @return Total memory usage in bytes
     */
    @Override
    public int sizeInBytes() {
        return mySize;
    }  
}

