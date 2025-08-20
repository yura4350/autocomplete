// 9:44
import java.util.Comparator;

/**
 * A comparator that compares Term objects based on a specified prefix length.
 * This comparator is essential for efficient prefix-based searching in autocomplete
 * implementations, allowing algorithms to find terms that share a common prefix.
 * 
 * The comparator uses a factory pattern to create instances with different prefix sizes,
 * making it easy to adjust the comparison behavior for different use cases.
 */
public class PrefixComparator implements Comparator<Term> {

    private int myPrefixSize; // size of prefix

    /**
     * Private constructor that sets the prefix size for comparison.
     * This constructor is called by the factory method getComparator.
     * 
     * @param prefix The number of characters to use for prefix comparison
     */
    private PrefixComparator(int prefix) {
        myPrefixSize = prefix;
    }

    /**
     * Factory method that creates and returns a PrefixComparator instance.
     * This method provides a clean way to obtain comparators without directly
     * calling the constructor.
     * 
     * @param prefix The size of the prefix to compare with
     * @return A new PrefixComparator configured with the specified prefix size
     */
    public static PrefixComparator getComparator(int prefix) {
        return new PrefixComparator(prefix);
    }

    /**
     * Compares two Term objects based on their word content, using only
     * the first myPrefixSize characters for comparison. If either word is
     * shorter than the prefix size, the comparison is made up to the length
     * of the shorter word.
     * 
     * @param v The first term to compare
     * @param w The second term to compare
     * @return Negative if v < w, zero if v == w, positive if v > w
     */
    @Override
    public int compare(Term v, Term w) {
        int smallerLength = Math.min(v.getWord().length(),w.getWord().length());
        
        if(smallerLength >= myPrefixSize){ // both words are "long enuf"
            for(int i = 0; i < myPrefixSize; i++){
                Character vChar = v.getWord().charAt(i);
                Character wChar = w.getWord().charAt(i);
                if(vChar != wChar){ // vChar is same as wChar
                    return vChar-wChar; // negative if v is before w
                }
            }
            return 0;
        } else{ // one or more of the words are too short
            for(int i = 0; i < smallerLength; i++){
                Character vChar = v.getWord().charAt(i);
                Character wChar = w.getWord().charAt(i);
                if(vChar != wChar){ // vChar is same as wChar
                     return vChar-wChar;
                }
            }
        }
        return Integer.compare(v.getWord().length(), w.getWord().length());
    }
}