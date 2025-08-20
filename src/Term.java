
/**
 * Represents a term (word) with an associated weight for use in autocomplete algorithms.
 * The weight indicates the relevance or frequency of the term, with higher weights
 * representing more important or commonly used terms.
 * 
 * This class provides comparison capabilities based on the word content and includes
 * methods for accessing the term's components and estimating memory usage.
 */

import java.util.Comparator;

public class Term implements Comparable<Term> {

	private String myWord;
	private double myWeight;

	/**
	 * Constructs a new Term with the specified word and weight.
	 * 
	 * @param word The word string for this term (must not be null)
	 * @param weight The weight/relevance score for this term (must be non-negative)
	 * @throws NullPointerException if word is null
	 * @throws IllegalArgumentException if weight is negative
	 */
	public Term(String word, double weight) {
		if (word == null) {
			throw new NullPointerException("no null strings");
		}
		if (weight < 0.0) {
			throw new IllegalArgumentException("no negative weigths: " + weight);
		}

		myWord = word;
		myWeight = weight;
	}
	
	/**
	 * Compares this term to another based on word content only.
	 * The weight is not considered in the comparison.
	 * 
	 * @param that The term to compare with
	 * @return Negative if this word comes before that word lexicographically,
	 *         positive if after, zero if equal
	 */
	@Override
	public int compareTo(Term that) {
		return myWord.compareTo(that.myWord);
	}

	/**
	 * Retrieves the word string for this term.
	 * 
	 * @return The word string
	 */
	public String getWord() {
		return myWord;
	}

	/**
	 * Retrieves the weight/relevance score for this term.
	 * 
	 * @return The weight value
	 */
	public double getWeight() {
		return myWeight;
	}

	/**
	 * Returns a string representation of this term in the format "(weight,word)".
	 * 
	 * @return Formatted string representation
	 */
	@Override
	public String toString() {
		return String.format("(%2.1f,%s)", myWeight, myWord);
	}
	
	/**
	 * Determines equality based on word content only, ignoring weight.
	 * Two terms are equal if they have the same word string.
	 * 
	 * @param o The object to compare with
	 * @return true if the words are equal, false otherwise
	 */
	@Override
	public boolean equals(Object o) {
		Term other = (Term) o;
		return this.compareTo(other) == 0;
	}
}
