class Test1{
    public static void main(String[] args) {
        System.out.println("line 1");
        try {
            // Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("we are handle exception");
        }
        
        System.out.println("line 3");
    }
}