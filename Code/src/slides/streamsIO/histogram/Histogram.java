package slides.streamsIO.histogram;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Histogram {
    public static class Pair {
        String k;
        int v;
        Pair (String w) { this(w, 1); }
        Pair (String w, int c) { this.k = w; this.v = c; }
        @Override public boolean equals(Object o) {
            if (o instanceof Pair p)
                return p.k.equals(k);
            return false;
        }
        @Override public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(k).append(": ");
            for (int i = 0; i < v; i++) sb.append('*');
            sb.append(' ').append(v).append('x');
            return sb.toString();
        }
    }

    private static List<Pair> histogramComputeMap(Map<String, Integer> hist, String filename) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = in.readLine()) != null) {
                line = line.toLowerCase().trim();
                if (line.isEmpty())
                    continue;
                String[] words = line.split("[\\s\\p{Punct}]+");
                for(String w: words) {
                    if (w.isEmpty()) continue;
                    //hist.compute(w, (k, v) -> v == null ? 1 : v + 1);
                    hist.compute(w, (k, v) -> v == null ? 1 : v + 1);
                }
            }
        }
        return hist.entrySet().stream().map((e) -> new Pair(e.getKey(), e.getValue())).toList();
    }

    public static List<Pair> histogramComputeHashMap(String filename) throws IOException {
        return histogramComputeMap(new HashMap<>(), filename);
    }
    public static List<Pair> histogramComputeTreeMap(String filename) throws IOException {
        return histogramComputeMap(new TreeMap<>(), filename);
    }

    public static void histogramPrint(List<Pair> list) {
        list.forEach(System.out::println);
    }
    private static int compareByLexic(Pair e1, Pair e2) {
        return e1.k.compareTo(e2.k);
    }
    private static int compareByOccurrences(Pair e1, Pair e2) {
        return e2.v - e1.v;
    }
    public static List<Pair> histogramSort(List<Pair> list, Comparator<Pair> cmp) {
        return list.stream().sorted(cmp).toList();
    }
    public static List<Pair> histogramSortByLexic(List<Pair> list) {
        return histogramSort(list, Histogram::compareByLexic);
    }
    public static List<Pair> histogramSortByOccurrences(List<Pair> list) {
        return histogramSort(list, Histogram::compareByOccurrences);
    }
    private static void histogramWithHashMapTest(String filename) throws IOException {
        long start = System.currentTimeMillis();
        List<Pair> hist = histogramComputeHashMap(filename);
        long end = System.currentTimeMillis();
        System.out.println("Histogram with HashMap compute time [size:" + hist.size() + "]: " + (end-start) + " milliseconds.");
        //histogramPrint(hist);
        //List<Pair> histByLexic = histogramSortByLexic(hist);
        //histogramPrint(histByLexic);
        //List<Pair> histByOccur = histogramSortByOccurrences(hist);
        //histogramPrint(histByOccur);
    }
    private static void histogramWithTreeMapTest(String filename) throws IOException {
        long start = System.currentTimeMillis();
        List<Pair> hist = histogramComputeTreeMap(filename);
        long end = System.currentTimeMillis();
        System.out.println("Histogram with TreeMap compute time [size:" + hist.size() + "]: " + (end-start) + " milliseconds.");
        histogramPrint(hist);
        //List<Pair> histByLexic = histogramSortByLexic(hist);
        //histogramPrint(histByLexic);
        //List<Pair> histByOccur = histogramSortByOccurrences(hist);
        //histogramPrint(histByOccur);
    }
    public static void main(String... args) {
        try {
            histogramWithHashMapTest(args[0]);
            histogramWithTreeMapTest(args[0]);
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}
