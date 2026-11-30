void main() {
    Comparator<Integer> ascending = (a, b) -> a - b;
    Comparator<Integer> descending = (a, b) -> b - a;
    Comparator<Integer> byAbs = (a, b) ->
            Math.abs(a) - Math.abs(b);
    Integer[] array = {5, -2, 8, 1, -9, 3};
    System.out.println("Исходный: " + Arrays.toString(array));
    Arrays.sort(array, ascending);
    System.out.println("По возрастанию: " + Arrays.toString(array));
    Arrays.sort(array, descending);
    System.out.println("По убыванию: " + Arrays.toString(array));
    Arrays.sort(array, byAbs);
    System.out.println("По возрастанию модулей: " + Arrays.toString(array));

    Predicate<Integer> isPositive = x -> x > 0;
    System.out.println("isPositive(5): " + isPositive.test(5));
    System.out.println("isPositive(-3): " + isPositive.test(-3));

    Function<Integer, Integer> square = x -> x*x;
    System.out.println("square(5): " + square.apply(5));

    Runnable helloLobachevsky = () ->
            System.out.println("Good Day, N.Lobachevsky!");
    helloLobachevsky.run();
}