void main() {

    // 1 ArrayIndexOutOfBoundsException
//    int[] array = {1, 2, 3};
//    System.out.println(array[10]);
    // 2 NullPointerException
//    Matrix m = null;
//    System.out.println(m.getRows());
    // 3 ArithmeticException
//    int x = 10 / 0;
//    System.out.println(x);

    Matrix m1 = null;
    try {
        m1 = new Matrix(-2, 3);
        Matrix m2 = new Matrix(2, 3);
        Matrix result = m1.add(m2);
        System.out.println(result);
        System.out.println(result.getRows()
                + "x"
                + result.getCols());
    }
    catch(NullPointerException e){
        System.out.println(e.getMessage());
    }
    catch (IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
    catch (Exception e){
        System.out.println("Другие исключения");
    }
    finally {
        System.out.println("finally выполняется всегда");
    }
    System.out.println(m1.getRows());
    System.out.println("Программа работает");
}