package preprocess;

import java.util.ArrayList;
import java.util.List;

public class CompressedTrie {
    private final TrieNode root = new TrieNode(); // nodeLabel = ""

    private long[] frequencies;
    private String[] terms;
    private final List<Long> freqList = new ArrayList<>();
    private final List<String> termList = new ArrayList<>();

    public void insert(String term, long frequency) {
        TrieNode current = root;
        int index = 0; // Where are we right now in the term string

        while (index < term.length()) {
            char ch = term.charAt(index);
            TrieNode child = current.children.get(ch);

            // DURUM 1: Bu harfle başlayan çocuk yok -> yeni dal ekle ve bitir
            if (child == null) {
                TrieNode newNode = new TrieNode();
                newNode.nodeLabel = term.substring(index);
                newNode.isEndOfWord = true;
                newNode.frequency = frequency;
                current.children.put(ch, newNode);
                return;
            }

            // Ortak önek (common prefix) uzunluğunu bul
            String label = child.nodeLabel;
            int commonLen = 0;
            while (commonLen < label.length()
                    && (index + commonLen) < term.length()
                    && label.charAt(commonLen) == term.charAt(index + commonLen)) {
                commonLen++;
            }

            // DURUM 2: Çocuğun etiketi tamamen eşleşti -> aşağı in
            if (commonLen == label.length()) {
                current = child;
                index += commonLen;
                // Eğer kelimenin sonuna geldiysek bu düğümü kelime sonu işaretle
                if (index == term.length()) {
                    current.isEndOfWord = true;
                    current.frequency = frequency;
                    return;
                }
            }
            // DURUM 3: Etiketin ortasında ayrıldık -> kenarı böl (split)
            else {
                // Ortak kısım için ara düğüm
                TrieNode splitNode = new TrieNode();
                splitNode.nodeLabel = label.substring(0, commonLen);
                current.children.put(ch, splitNode);

                // Eski çocuğun kalan kısmı
                child.nodeLabel = label.substring(commonLen);
                splitNode.children.put(child.nodeLabel.charAt(0), child);

                index += commonLen;
                // Eğer yeni kelimede hâlâ harf kaldıysa yeni dal aç
                if (index < term.length()) {
                    TrieNode newNode = new TrieNode();
                    newNode.nodeLabel = term.substring(index);
                    newNode.isEndOfWord = true;
                    newNode.frequency = frequency;
                    splitNode.children.put(newNode.nodeLabel.charAt(0), newNode);
                } else {
                    // Yeni kelime tam splitNode'da bitti
                    splitNode.isEndOfWord = true;
                    splitNode.frequency = frequency;
                }
                return;
            }
        }
    }
    // Ekleme bittikten sonra bir kez çağrılır: [left, right] ve A/terms dizilerini doldurur
    public void buildIndex() {
        freqList.clear();
        termList.clear();
        dfs(root, new StringBuilder());

        frequencies = new long[freqList.size()];
        terms = new String[termList.size()];
        for (int i = 0; i < freqList.size(); i++) {
            frequencies[i] = freqList.get(i);
            terms[i] = termList.get(i);
        }
        freqList.clear();
        termList.clear();
    }

    private void dfs(TrieNode node, StringBuilder path) {
        int prevLen = path.length();
        path.append(node.nodeLabel);

        int startRank = freqList.size();

        if (node.isEndOfWord) {
            freqList.add(node.frequency);
            termList.add(path.toString());
        }

        for (TrieNode child : node.children.values()) {
            dfs(child, path);
        }

        int endRank = freqList.size() - 1;
        if (startRank <= endRank) {
            node.left = startRank;
            node.right = endRank;
        }

        path.setLength(prevLen);
    }

    // Prefix'e karşılık gelen [left, right] aralığını döndürür; yoksa null
    public int[] findPrefixRange(String prefix) {
        TrieNode current = root;
        int index = 0;

        while (index < prefix.length()) {
            char ch = prefix.charAt(index);
            TrieNode child = current.children.get(ch);
            if (child == null) {
                return null;
            }

            String label = child.nodeLabel;
            int commonLen = 0;
            while (commonLen < label.length()
                    && (index + commonLen) < prefix.length()
                    && label.charAt(commonLen) == prefix.charAt(index + commonLen)) {
                commonLen++;
            }

            // Prefix kenarın ortasında bittiyse eşleşme doğrudan bu child'ın altındadır
            if (index + commonLen == prefix.length()) {
                return (child.left != -1) ? new int[]{child.left, child.right} : null;
            }

            // Ortada farklı bir karaktere denk geldiysek eşleşme yok
            if (commonLen < label.length()) {
                return null;
            }

            current = child;
            index += commonLen;
        }

        return (current.left != -1) ? new int[]{current.left, current.right} : null;
    }

    public long[] getFrequencies() {
        return frequencies;
    }

    public String[] getTerms() {
        return terms;
    }
}
