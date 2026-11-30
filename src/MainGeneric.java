void main() {
    Integer[] ints = {5, 2, 8, 1, 9, 3};
    GenericSort.sort(ints);
    System.out.println("sort(Integer): " + Arrays.toString(ints));

    Double[] doubles = {3.14, 2.71, 1.41, 1.73};
    GenericSort.sort(doubles);
    System.out.println("sort(Double): " + Arrays.toString(doubles));

    String[] words = {"матан", "алгебра", "ангем", "программирование"};
    GenericSort.sort(words);
    System.out.println("sort(String): " + Arrays.toString(words));
}