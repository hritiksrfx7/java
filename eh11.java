class Test{
    public static void main(String[] args) {
        try{
             System.out.println("we are in try block");
             System.out.println(6/0);
             Thread.sleep(1000);
        }
        catch(ArithmeticException | InterruptedException e){
               System.out.println(e.getMessage());
               e.printStackTrace();
               System.out.println(e);
        }
    }
}