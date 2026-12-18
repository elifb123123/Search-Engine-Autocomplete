package preprocess;

import java.util.TreeMap;

public class TrieNode {
   //keeps nodes in sorted order based on character
    TreeMap<Character, TrieNode> children = new TreeMap<>();

    // node label, which is the characters this node represents
    String nodeLabel = "";

    boolean isEndOfWord = false;
    long frequency = 0;

    // word range in the dataset, for easy frequency searching
    int left = -1;
    int right = -1;
}