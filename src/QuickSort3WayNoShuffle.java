public class QuickSort3WayNoShuffle extends QuickSort3Way{
    @Override
    public String getName() { return "Quick Sort (3-way) No Shuffle"; }

    @Override
    protected boolean useShuffle() { return false; }
}
