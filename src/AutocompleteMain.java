import java.io.File;
import java.io.FileNotFoundException;
import javax.swing.SwingUtilities;

/**
 * Main entry point for the Autocomplete application. This class provides a simple
 * way to launch the autocomplete GUI with different algorithm implementations.
 * 
 * Users can easily switch between the three available autocomplete implementations
 * by modifying the AUTOCOMPLETOR_CLASS_NAME constant, allowing for easy comparison
 * of different approaches.
 */
public class AutocompleteMain {

	final static String BRUTE_AUTOCOMPLETE = "BruteAutocomplete";
	final static String BINARY_SEARCH_AUTOCOMPLETE = "BinarySearchAutocomplete";
	final static String HASHLIST_AUTOCOMPLETE = "HashListAutocomplete";

	/* Configuration: Choose which autocomplete implementation to use */

	
	//final static String AUTOCOMPLETOR_CLASS_NAME = BRUTE_AUTOCOMPLETE;
	final static String AUTOCOMPLETOR_CLASS_NAME = BINARY_SEARCH_AUTOCOMPLETE;
	//final static String AUTOCOMPLETOR_CLASS_NAME = HASHLIST_AUTOCOMPLETE;
	
	/**
	 * Main method that launches the autocomplete application. The method first
	 * prompts the user to select a data file, then launches the GUI with the
	 * specified autocomplete implementation.
	 * 
	 * @param args Command line arguments (not used)
	 * @throws FileNotFoundException if the selected file cannot be found
	 */
	public static void main(String[] args) throws FileNotFoundException {
		final int K = 10; // Number of autocomplete suggestions to display

		File file = FileSelector.selectFile();
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				new AutocompleteGUI(file.getAbsolutePath(),
					K, AUTOCOMPLETOR_CLASS_NAME).setVisible(true);
			}
		});
	}
}
