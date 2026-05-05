class Test {
    void studentDetails(){
        System.out.println("Devansh is sleeping");
    }
    void HOD(){
        studentDetails();
    }
    void Director(){
        HOD();
    }
    void Assistance(){
        Director();
    }
    public static void main(String[] args) {
        Test t = new Test();
        try{
            t.Assistance();
        }catch(ArithmeticException ae){
             System.out.println(10/2);
        }
    }
}