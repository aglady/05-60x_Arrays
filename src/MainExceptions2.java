void main() {
   try {
        method1();
    }catch (IllegalArgumentException e) {
        System.out.println("Поймали в main");
    }
}
static void method1() {
    try {
        method2();
    }finally {
        System.out.println("Не обработано: method1");
    }
}
static void method2() {
    Matrix m1 = new Matrix(2, 3);
    Matrix m2 = new Matrix(3, 2);
    try {
        m1.add(m2);  // throw
    }finally {
        System.out.println("Не можем сложить: method2");
    }
}
