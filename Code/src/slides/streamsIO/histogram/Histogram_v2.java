package slides.streamsIO.histogram;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Histogram_v2 {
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
    }

    private static List<Pair> histogramComputeList(List<Pair> hist, String filename) {
        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            String line;
            Pair aux = new Pair(null);
            while ((line = in.readLine()) != null) {
                line = line.toLowerCase().trim();
                if (line.isEmpty()) continue;
                String[] words = line.split("[\\s\\p{Punct}]+");
                for (String w : words) {
                    if (w.isEmpty())
                        continue;
                    aux.k = w;
                    int i = hist.indexOf(aux);
                    if (i == -1)
                        hist.add(new Pair(w));
                    else {
                        Pair p = hist.get(i);
                        p.v += 1;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return hist;
    }
    public static List<Pair> histogramComputeArrayList(String filename) {
        return histogramComputeList(new ArrayList<>(), filename);
    }
    public static List<Pair> histogramComputeLinkedList(String filename) {
        return histogramComputeList(new LinkedList<>(), filename);
    }

    private static List<Pair> histogramComputeMap(Map<String, Integer> hist, String filename) {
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
        catch (IOException e) {
            e.printStackTrace();
        }
        return hist.entrySet().stream().map((e) -> new Pair(e.getKey(), e.getValue())).toList();
    }

    public static List<Pair> histogramComputeHashMap(String filename) {
        return histogramComputeMap(new HashMap<>(), filename);
    }
    public static List<Pair> histogramComputeTreeMap(String filename) {
        return histogramComputeMap(new TreeMap<>(), filename);
    }

    private static void printEntry(String k, Integer v) {
        System.out.print(k + ": ");
        for (int i = 0; i < v; i++) System.out.print('*');
        System.out.println(" " + v + 'x');
    }
//    public static void histogramPrint(Map<String, Integer> map) {
//        map.forEach(HistogramApp::printEntry);
//    }
    public static void histogramPrint(List<Pair> list) {
        list.forEach(p -> printEntry(p.k, p.v));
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
        return histogramSort(list, Histogram_v2::compareByLexic);
    }
    private static List<Pair> histogramSortByOccurrences(List<Pair> list) {
        return histogramSort(list, Histogram_v2::compareByOccurrences);
    }
    private static void histogramWithArrayListTest(String filename) {
        long start = System.currentTimeMillis();
        List<Pair> hist = histogramComputeArrayList(filename);
        long end = System.currentTimeMillis();
        System.out.println("Histogram with ArrayList compute time [size:" + hist.size() + "]: " + (end-start) + " milliseconds.");
        //histogramPrint(hist);
        //List<Pair> histByLexic = histogramSortByLexic(hist);
        //histogramPrint(histByLexic);
        //List<Pair> histByOccur = histogramSortByOccurrences(hist);
        //histogramPrint(histByOccur);
    }
    private static void histogramWithLinkedListTest(String filename) {
        long start = System.currentTimeMillis();
        List<Pair> hist = histogramComputeLinkedList(filename);
        long end = System.currentTimeMillis();
        System.out.println("Histogram with LinkedList compute time [size:" + hist.size() + "]: " + (end-start) + " milliseconds.");
        //histogramPrint(hist);
        //List<Pair> histByLexic = histogramSortByLexic(hist);
        //histogramPrint(histByLexic);
        //List<Pair> histByOccur = histogramSortByOccurrences(hist);
        //histogramPrint(histByOccur);
    }
    private static void histogramWithHashMapTest(String filename) {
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
    private static void histogramWithTreeMapTest(String filename) {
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
        histogramWithLinkedListTest(args[0]);
        histogramWithArrayListTest(args[0]);
        histogramWithHashMapTest(args[0]);
        histogramWithTreeMapTest(args[0]);
    }
}
