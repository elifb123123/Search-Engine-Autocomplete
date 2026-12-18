public class CompressedTrie {
    private final TrieNode root = new TrieNode(); // nodeLabel = ""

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
}
