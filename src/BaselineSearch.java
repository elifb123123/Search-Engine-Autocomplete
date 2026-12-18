import java.util.ArrayList;
import java.util.List;

public class BaselineSearch {
    private final long[] frequencies;
    private final String[] terms;

    public BaselineSearch(long[] frequencies, String[] terms) {
        this.frequencies = frequencies;
        this.terms = terms;
    }

    public List<Integer> topK(int left, int right, int k) {
        List<Integer> indices = new ArrayList<>(right - left + 1);
        for (int i = left; i <= right; i++) {
            indices.add(i);
        }

        // Frekansa göre büyükten küçüğe, eşitlikte alfabetik sırala
        indices.sort((a, b) -> {
            int cmp = Long.compare(frequencies[b], frequencies[a]);
            if (cmp != 0) {
                return cmp;
            }
            return terms[a].compareTo(terms[b]);
        });

        int limit = Math.min(k, indices.size());
        return indices.subList(0, limit);
    }
}

