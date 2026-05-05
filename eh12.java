class Test{
    void m1() throws ArithmeticException{
  System.out.println(10/0);
    }
    void m2() throws ArithmeticException{
        m1();
    }
        public static void main(String[] args) {
            Test t = new Test();
            t.m2();
        }
}