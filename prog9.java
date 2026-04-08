 class Test {
    int a = 10;
    static int b = 20;

    void m1(){
        //instace method
        System.out.println(a);
        System.out.println(Test.b);
    }

    public static void main(String[] args) {
        Test t = new Test();
        System.out.println(t.a);
         //System.out.println(t.b);
          System.out.println(Test.b);
           System.out.println(b);
           t.m1();
          
          
    }
     
    }

