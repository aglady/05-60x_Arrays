public class GenericSort {
    public static <T extends Comparable<T>> void sort(T[] array){
        if (array == null || array.length < 2) return;
        quickSort3Way(array, 0, array.length - 1);
    }

    private static <T extends Comparable<T>>
    void quickSort3Way(T[] array, int low, int high) {
        if (low >= high) return;

        T pivot = array[low + (int) (Math.random() * (high - low + 1))];
        int lt = low;
        int gt = high;
        int i = low;

        while (i <= gt) {
            if (array[i].compareTo(pivot) < 0) {
                swap(array, i, lt);
                i++;
                lt++;
            } else{
                if (array[i].compareTo(pivot) > 0) {
                    swap(array, i, gt);
                    gt--;
                } else {
                    i++;
                }
            }
        }
        quickSort3Way(array, low, lt - 1);
        quickSort3Way(array, gt + 1, high);
    }

    private static <T> void swap(T[] array, int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
