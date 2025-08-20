# Autocomplete Implementation Project

A comprehensive Java implementation of autocomplete algorithms with multiple data structure approaches. This project demonstrates the trade-offs between different autocomplete implementations in terms of time complexity, space complexity, and practical performance.

## Project Overview

This project implements three different autocomplete algorithms:

1. **BruteAutocomplete** - A simple O(N + M log(k)) implementation using linear search
2. **BinarySearchAutocomplete** - An efficient O(log(N) + M log(k)) implementation using binary search on sorted data
3. **HashListAutocomplete** - A fast O(1) implementation using hash maps with increased memory usage

## Features

- **Interactive GUI** for testing autocomplete functionality
- **Multiple data sources** including word lists, company names, and website rankings
- **Performance benchmarking** tools to compare algorithm efficiency
- **Comprehensive testing** with JUnit test suites
- **Memory usage analysis** for each implementation

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- JUnit testing framework (included in lib/ folder)

### Running the Application

1. **Compile the project**:
   ```bash
   javac -cp "lib/*:src" src/*.java
   ```

2. **Run the main application**:
   ```bash
   java -cp "lib/*:src" AutocompleteMain
   ```

3. **Select a data file** from the file chooser dialog
4. **Type in the search box** to see autocomplete suggestions

### Available Data Files

The project includes several datasets for testing:
- `words-333333.txt` - Large English word list (recommended for testing)
- `fortune1000.txt` - Fortune 1000 company names
- `alexa.txt` - Top websites by traffic
- `baby-names.txt` - Popular baby names
- `threeletterwords.txt` - Three-letter combinations
- `fourletterwords.txt` - Four-letter combinations

## Implementation Details

### BruteAutocomplete
- **Time Complexity**: O(N + M log(k))
- **Space Complexity**: O(1) additional space
- **Best for**: Small datasets or when memory is limited

### BinarySearchAutocomplete
- **Time Complexity**: O(log(N) + M log(k))
- **Space Complexity**: O(1) additional space
- **Best for**: Large datasets where search efficiency matters

### HashListAutocomplete
- **Time Complexity**: O(1) for topMatches
- **Space Complexity**: O(N × P) where P is max prefix length
- **Best for**: Applications requiring real-time response

## Testing and Benchmarking

### Running Tests
```bash
java -cp "lib/*:src" org.junit.platform.console.ConsoleLauncher --class-path src --scan-class-path
```

### Performance Benchmarking
```bash
java -cp "lib/*:src" BenchMarkForAutocomplete
```

The benchmark tool will test all three implementations across different datasets and provide timing comparisons.

## Project Structure

```
autocomplete/
├── src/                    # Java source files
│   ├── AutocompleteMain.java      # Main entry point
│   ├── AutocompleteGUI.java       # GUI interface
│   ├── Autocompletor.java         # Interface definition
│   ├── BruteAutocomplete.java     # Linear search implementation
│   ├── BinarySearchAutocomplete.java  # Binary search implementation
│   ├── HashListAutocomplete.java  # Hash map implementation
│   ├── BinarySearchLibrary.java   # Binary search utilities
│   ├── PrefixComparator.java      # String prefix comparison
│   ├── Term.java                  # Term with weight data structure
│   └── [test files]               # JUnit test classes
├── data/                   # Dataset files
├── lib/                    # JUnit libraries
├── docs/                   # Detailed documentation
└── figures/                # Screenshots and diagrams
```

## Performance Analysis

The project includes tools to analyze the performance characteristics of each implementation:

- **Initialization time** - How long it takes to set up each data structure
- **Search time** - Response time for different query lengths
- **Memory usage** - Estimated memory consumption for each implementation
- **Scalability** - Performance with different dataset sizes

## Customization

You can easily switch between implementations by modifying the `AUTOCOMPLETOR_CLASS_NAME` constant in `AutocompleteMain.java`:

```java
// Choose your preferred implementation:
final static String AUTOCOMPLETOR_CLASS_NAME = BRUTE_AUTOCOMPLETE;
//final static String AUTOCOMPLETOR_CLASS_NAME = BINARY_SEARCH_AUTOCOMPLETE;
//final static String AUTOCOMPLETOR_CLASS_NAME = HASHLIST_AUTOCOMPLETE;
```

## Learning Objectives

This project demonstrates:
- **Algorithm design** and implementation trade-offs
- **Data structure selection** based on use case requirements
- **Performance analysis** and benchmarking techniques
- **Java programming** best practices including interfaces and generics
- **Testing strategies** with JUnit framework

## Future Enhancements

Potential improvements for this project:
- Add support for fuzzy matching
- Implement caching mechanisms
- Add support for dynamic term updates
- Create web-based interface
- Add support for multiple languages

## Contributing

Feel free to extend this project with additional algorithms, data structures, or features. The modular design makes it easy to add new autocomplete implementations.

## License

This project is open source and available for educational and personal use.

