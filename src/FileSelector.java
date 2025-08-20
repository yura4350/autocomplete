import javax.swing.*;
import javax.swing.filechooser.FileFilter;
import java.io.File;

/**
 * Utility class that provides a thread-safe file dialog for loading and saving files.
 * This class simplifies file selection operations throughout the autocomplete application
 * by providing a consistent interface for file operations.
 * 
 * The FileSelector maintains state between operations to remember the user's last
 * directory selection, improving the user experience.
 */
class FileSelector {
    // result of selection
    private static File[] ourFiles;
    // File chooser that remembers the last directory used
    private static JFileChooser ourChooser = new JFileChooser();
    static {
        ourChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        ourChooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
    }

    /**
     * Displays a file selection dialog for choosing a single file.
     * 
     * @return The selected File object, or null if no file was selected
     */
    public static File selectFile () {
        // guaranteed to have one element, though it may be null
        return selectFiles(null, false, true)[0];
    }

    /**
     * Displays a file selection dialog for choosing a single file with specific extensions.
     * 
     * @param extensionAccepted Array of accepted file extensions (e.g., {"txt", "csv"})
     * @return The selected File object, or null if no file was selected
     */
    public static File selectFile (String[] extensionAccepted) {
        // guaranteed to have one element, though it may be null
        return selectFiles(extensionAccepted, false, true)[0];
    }

    /**
     * Displays a file selection dialog for choosing multiple files.
     * 
     * @return Array of selected File objects
     */
    public static File[] selectFiles () {
        return selectFiles(null, true, true);
    }

    /**
     * Displays a file selection dialog for choosing multiple files with specific extensions.
     * 
     * @param extensionAccepted Array of accepted file extensions
     * @return Array of selected File objects
     */
    public static File[] selectFiles (String[] extensionAccepted) {
        return selectFiles(extensionAccepted, true, true);
    }

    /**
     * Displays a file save dialog for saving a file with any extension.
     * 
     * @return The File object representing where to save, or null if cancelled
     */
    public static File saveFile () {
        // guaranteed to have one element, though it may be null
        return selectFiles(null, false, false)[0];
    }

    /**
     * Displays a file save dialog for saving a file with specific extensions.
     * 
     * @param extensionAccepted Array of accepted file extensions
     * @return The File object representing where to save, or null if cancelled
     */
    public static File saveFile (String[] extensionAccepted) {
        // guaranteed to have one element, though it may be null
        return selectFiles(extensionAccepted, false, false)[0];
    }

    /**
     * Core method that handles all file selection operations. This method configures
     * the file chooser based on the parameters and displays the appropriate dialog.
     * 
     * @param extensionAccepted Array of accepted file extensions, or null for all files
     * @param allowMultiple Whether to allow multiple file selection
     * @param openForRead Whether this is an open operation (true) or save operation (false)
     * @return Array of selected File objects
     */
    private static File[] selectFiles (String[] extensionAccepted,
                                       final boolean allowMultiple,
                                       final boolean openForRead) {
        ourChooser.setMultiSelectionEnabled(allowMultiple);
        ourChooser.setFileFilter(new ChooserFilter(extensionAccepted));

        try {
            ourFiles = null;
            SwingUtilities.invokeAndWait(new Runnable() {
                @Override
                public void run () {
                    int result = 0;
                    if (openForRead) {
                        result = ourChooser.showOpenDialog(null);
                    }
                    else {
                        result = ourChooser.showSaveDialog(null);
                    }
                    if (result == JFileChooser.CANCEL_OPTION) {
                        ourFiles = new File[] { null };
                    } else {
                        try {
                            if (allowMultiple) {
                                ourFiles = ourChooser.getSelectedFiles();
                            } else {
                                ourFiles = new File[] { ourChooser.getSelectedFile() };
                            }
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, e.toString());
                        }
                    }
                }
            });
            return ourFiles;
        } catch (Exception e) {
            // it is still an exception, just not one required to be handled
            throw new RuntimeException(e);
        }
    }


    // This class implements a filter for image file names.
    static class ChooserFilter extends FileFilter {
        private String myExtensions;

        public ChooserFilter (String[] extensionsAccepted) {
            if (extensionsAccepted != null) {
                myExtensions = String.format("(?i).*\\.(%s)", String.join("|", extensionsAccepted));
            }
        }
        @Override
        public boolean accept (File f) {
            if (myExtensions != null) {
                return f.getName().matches(myExtensions) || f.isDirectory();
            } else {
                return true;
            }
        }
        @Override
        public String getDescription () {
            // BUGBUG: useful?
            return "Files";
        }
    }
}
