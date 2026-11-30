import java.util.Comparator;

public class SortedIntArray {
    private IntArray array;
    private Comparator<Integer> comparator;

    public int get(int index){
        return array.get(index);
    }

    public void set(int index, int value){
        array.set(index, value);
        sort();
    }

    public SortedIntArray(
            IntArray array,
            Comparator<Integer> comparator
    ){
        this.array = new IntArray(array);
        this.comparator = comparator;
        sort();
    }

    private void sort(){
        if (array == null || array.length() < 2) return;
        quickSort3Way(0, array.length() - 1);
    }

    private void quickSort3Way(int low, int high) {
        if (low >= high) return;

        int pivot = array.get(low + (int) (Math.random() * (high - low + 1)));
        int lt = low;
        int gt = high;
        int i = low;

        while (i <= gt) {
            if (comparator.compare(array.get(i), pivot) < 0) {
                swap(i, lt);
                i++;
                lt++;
            } else if (comparator.compare(array.get(i),pivot) > 0) {
                swap(i, gt);
                gt--;
            } else {
                i++;
            }
        }
        quickSort3Way(low, lt - 1);
        quickSort3Way(gt + 1, high);
    }

    private void swap(int i, int j){
        int temp = array.get(i);
        array.set(i, array.get(j));
        array.set(j, temp);
    }


    public String toString() {
        return array.toString();
    }

    public int indexOf(int target) {
        int left = 0;
        int right = array.length() - 1;
        while (left <= right){
            int mid = left + (right - left) / 2;
            if (array.get(mid) == target){
                return mid;
            } else if (array.get(mid) < target){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
