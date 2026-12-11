import java.util.Random;
/**
 * Lab 4, Day 2: 3-way quicksort
 *
 * The shuffle and the base case are done for you.
 * You write TODOs 1-3 in quickSort, and the whole partition method (TODO
 4).
 */
public class QuickSort3Way implements SortAlgorithm {
    private final Random random = new Random();
    @Override
    public String getName() { return "Quick Sort (3-way)"; }

// Quick Sort (3-way, no shuffle) turns this off. Don't change it here.
    protected boolean useShuffle() { return true; }

    @Override
    public void sort(SortArray arr) {
        if (useShuffle()) {
            shuffle(arr); // protects against the worst case
        }
        quickSort(arr, 0, arr.size() - 1); // sort the whole list
    }

    // DONE FOR YOU: put the list in a random order (Knuth shuffle), same as Day 1.
    private void shuffle(SortArray arr) {
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            int r = i + random.nextInt(n - i); // random spot from i to n - 1
            if (r != i) {
                arr.swap(i, r);
            }
        }
    }
    // Sort lo..hi in three parts: smaller than the pivot, equal to it, bigger than it.
    private void quickSort(SortArray arr, int lo, int hi) {
        if (lo >= hi) return; // 0 or 1 item: already sorted (base case)

        // TODO 1: Partition lo..hi. partition returns two numbers, {lt, gt}:
        // the equal part runs from lt to gt.
        // Replace {lo, hi} below with a call to partition.

        int[] eq = partition(arr, lo, hi);

        int lt = eq[0];
        int gt = eq[1];
        arr.mark("lo=" + lo + " lt=" + lt + " gt=" + gt + " hi=" + hi); // one trace-table row per partition (keep this)

        // TODO 2: Quicksort the smaller part (lo to lt - 1).
        quickSort(arr, lo, lt-1);
        // TODO 3: Quicksort the bigger part (gt + 1 to hi).
        quickSort(arr, gt+1, hi);
}
// TODO 4: Write the 3-way partition from scratch, using the rules from your packet.
//
// Partition lo..hi around the pivot's value. Afterward:
// lo..lt-1 are smaller than the pivot, lt..gt are equal to it, gt+1..hi are bigger.
// Return the two ends of the equal part: return new int[] {lt, gt};
//
// - Save the pivot's value first: Item pivot = arr.get(lo); The pivot item itself moves.
// - Start: lt = lo, i = lo + 1, gt = hi. Keep going while i <= gt.
// - Smaller (arr.less(arr.get(i), pivot)): swap it with lt, then move lt and i right.
// - Bigger (arr.less(pivot, arr.get(i))): swap it with gt, then move gt left. i stays.
// - Equal: move i right.
//
// Use only arr.get, arr.less and arr.swap, so the visualizer counts your work.
    private int[] partition(SortArray arr, int lo, int hi) {
        int i = lo + 1;
        int lt = lo;
        int gt = hi;

        Item pivot = arr.get(lo);

        while (i <= gt) {
            if (arr.less(arr.get(i), pivot)) {
                arr.swap(lt++, i++);
            }
            else if (arr.less(pivot, arr.get(i))) {
                arr.swap(gt--, i);
            }
            else {
                i++;
            }
        }

        return new int[] {lt, gt};
    }
}
