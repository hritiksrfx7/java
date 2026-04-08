 class Test {
    int a=3;
    static int b=5;
    
     void m1(){
          System.out.println(a);
          System.out.println(Test.b);
     }
    public static void main(String[] args) {
     //  int c;
        Test t1 = new Test();
        //  Test t2 = new Test();
        //   Test t3 = new Test();
        //   Test.b = 20;
        //   t2.a = 25;
        //   Test.b = 25;
        // System.out.println(t1.a);
        // System.out.println(t2.a);
        // System.out.println(t3.a);
        // System.out.println(Test.b);
             t1.m1();

               

    }
}
