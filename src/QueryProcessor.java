import preprocess.CompressedTrie;

import java.util.List;

public class QueryProcessor {
    // This class is responsible for performing searches based on the chosen method.
    // It contains methods to perform baseline search, sparse table search, and Fischer-Heun search.

    private final CompressedTrie trie;
    private final BaselineSearch baseline;

    public QueryProcessor(CompressedTrie trie) {
        this.trie = trie;
        this.baseline = new BaselineSearch(trie.getFrequencies(), trie.getTerms());
    }

    public String search(String prefix, int k, int methodChoice) {
        switch (methodChoice) {
            case 1:
                return baselineSearch(prefix, k);
            case 2:
                return sparseTableSearch(prefix, k);
            case 3:
                return fischerHeunSearch(prefix, k);
            default:
                return "Invalid search method choice.";
        }
    }

    private String baselineSearch(String prefix, int k) {
        int[] range = trie.findPrefixRange(prefix);
        if (range == null) {
            return "No matches found.";
        }

        List<Integer> results = baseline.topK(range[0], range[1], k);
        return formatResults(results);
    }

    private String sparseTableSearch(String prefix, int k) {
        // Implement the sparse table search logic here
        return "Sparse Table search results for prefix: " + prefix + ", k: " + k;
    }

    private String fischerHeunSearch(String prefix, int k) {
        // Implement the Fischer-Heun search logic here
        return "Fischer-Heun search results for prefix: " + prefix + ", k: " + k;
    }

    private String formatResults(List<Integer> indices) {
        long[] frequencies = trie.getFrequencies();
        String[] terms = trie.getTerms();
        StringBuilder sb = new StringBuilder();

        for (int idx : indices) {
            sb.append(terms[idx])
                    .append("\t")
                    .append(frequencies[idx])
                    .append("\n");
        }
        return sb.toString().trim();
    }
}