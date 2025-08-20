import java.util.List;

/**
 * Core interface for autocomplete implementations. This interface defines the contract
 * that all autocomplete algorithms must implement, providing methods for finding
 * top-k matches given a string prefix.
 * 
 * The interface includes memory size constants for accurate memory usage estimation
 * across different implementations.
 */
public interface Autocompletor {
	
	public static int BYTES_PER_DOUBLE = 8;
	public static int BYTES_PER_CHAR = 2;
	public static int BYTES_PER_INT = 4;
	public static int BYTES_PER_BOOL = 1;

	/**
	 * Finds and returns the top k matching terms for a given prefix, sorted in
	 * descending order by weight. This is the core method that all autocomplete
	 * implementations must provide.
	 * 
	 * @param prefix The string prefix to search for
	 * @param k The maximum number of results to return
	 * @return List of matching terms sorted by weight (highest first), or empty list if no matches
	 */
	public List<Term> topMatches(String prefix, int k);
	
	/**
	 * Initializes the autocomplete data structure with the provided terms and weights.
	 * This method should be called during construction to set up the internal state
	 * needed for efficient autocomplete operations.
	 * 
	 * @param terms Array of strings representing the words/terms
	 * @param weights Corresponding weights for each term (higher weight = more relevant)
	 */
	public void initialize(String[] terms, double[] weights);
	
	/**
	 * Calculates and returns the total memory usage in bytes for this autocomplete
	 * implementation. This includes all stored strings, doubles, and any additional
	 * data structures used for efficiency.
	 * 
	 * @return Total memory usage in bytes after initialization
	 */
	public int sizeInBytes();

}
