void main() {
    int size = 10;
    IntArray array = new IntArray(size);
    System.out.println(array);
    Comparator<Integer> ascending = (a, b) -> a - b;
    Comparator<Integer> descending = (a, b) -> b - a;
    Comparator<Integer> byAbs = (a, b) ->
            Math.abs(a) - Math.abs(b);
    SortedIntArray sortedArray = new SortedIntArray(array, byAbs);
    System.out.println(sortedArray);
    System.out.println(array);
    sortedArray.set(0, 100);
    System.out.println(sortedArray);

    System.out.println("\nПоиск элемента");
    System.out.println("indexOf(5) в IntArray: " + array.indexOf(5));
    System.out.println("indexOf(5) в SortedIntArray: " + sortedArray.indexOf(5));
    System.out.println("indexOf(1000) в SortedIntArray: " + sortedArray.indexOf(1000));


}