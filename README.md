# Huffman Coding Implementation in Java

A complete implementation of the Huffman Coding algorithm for text compression and decompression in Java.

## 📖 Description

This project implements the Huffman Coding algorithm, a lossless data compression technique that assigns variable-length codes to characters based on their frequency of occurrence. More frequent characters receive shorter codes, resulting in efficient compression.

## ✨ Features

- **Encoding**: Compress text strings using Huffman coding
- **Decoding**: Decompress Huffman-encoded bit streams back to original text
- **Frequency Analysis**: Build frequency tables for character analysis
- **Huffman Tree Construction**: Create optimal binary trees for encoding
- **Compression Statistics**: Display compression ratios and bit savings

## 🏗️ Project Structure

```
src/huffmancoding/
├── Encoder.java              # Encodes text using Huffman algorithm
├── Decoder.java              # Decodes Huffman-encoded bit streams
├── HuffmanTree.java          # Builds and manages the Huffman tree
├── HuffmanTreeNode.java      # Node structure for the Huffman tree
├── HuffmanFrequencyTable.java # Analyzes character frequencies
├── TableItem.java            # Represents encoding table entries
└── Tester.java               # Demo and testing class
```

## 🚀 How It Works

1. **Frequency Analysis**: Analyzes input text to count character occurrences
2. **Tree Construction**: Builds a binary tree using a priority queue based on frequencies
3. **Code Generation**: Traverses the tree to assign binary codes (0s and 1s)
4. **Encoding**: Replaces each character with its corresponding binary code
5. **Decoding**: Traverses the tree using the bit stream to retrieve original characters

## 💻 Usage

Run the `Tester.java` class to see a demonstration:

```java
String test = "My Test works totally fine";
HuffmanFrequencyTable table = new HuffmanFrequencyTable(test);
HuffmanTree tree = new HuffmanTree(table.getTable());
Encoder encoder = new Encoder(tree, table.getTable());
String encoded = encoder.result(test);
String decoded = Decoder.decode(encoded, tree);
```

### Example Output:
```
Testing String: My Test works totally fine
Encoded bit stream: 101010110011...
Total number of bits without Huffman coding: 216
Total number of bits with Huffman coding: 125
Decoded String: My Test works totally fine
```

## 🛠️ Building and Running

This project uses Apache Ant for building:

```bash
# Build the project
ant compile

# Run the tester
ant run
```

Or compile manually:
```bash
javac src/huffmancoding/*.java
java -cp src huffmancoding.Tester
```

## 📚 Algorithm Complexity

- **Time Complexity**: O(n log n) where n is the number of unique characters
- **Space Complexity**: O(n) for storing the frequency table and tree

## 🎓 Learning Outcomes

This project demonstrates:
- Data structure implementation (Binary Trees, Priority Queues)
- Greedy algorithms
- File compression techniques
- Object-oriented design in Java

## 👤 Author

**Hina Amin**

## 📝 License

This project is available for educational and personal use.

## 🤝 Contributing

Feel free to fork this project and submit pull requests for improvements!

---

*This is an educational project demonstrating the Huffman Coding algorithm for data compression.*
