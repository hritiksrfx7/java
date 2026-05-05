class Test{
    void studentInfo() throws InterruptedException{
         System.out.println("Devansh is slepping");
         Thread.sleep(30000);
    }
    void HOD() throws InterruptedException{
      studentInfo();
    }
    void Director() {
          try{
            HOD();
          } catch(Exception e) {
            System.out.println("Handle");
          }
    }
    void Assistance()  {
     Director();
    }
    public static void main(String[] args) {
        Test t = new Test();
        t.Assistance();
    }
}