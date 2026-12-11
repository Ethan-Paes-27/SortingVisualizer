public class QuickSortNoShuffle extends QuickSort{
    @Override
    public String getName() { return "Quick Sort No Shuffle"; }

    @Override
    protected boolean useShuffle() { return false; }
}
