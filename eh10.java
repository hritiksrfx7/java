class Test10{
    
    public static void main(String[] args ) {
        System.out.println("we are stuying try with multiple catch");
        try{
             System.out.print(10/2);
             int[] arr = {10,20,30,40};
              System.out.println(arr[6]);
        }
        catch(ArithmeticException e){
        System.out.println(10/2);
        }
        catch(Exception e){
            System.out.println("Handle index out of bound");
        }
    }
}