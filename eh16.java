// unchecked
// class InvalidAgeException extends RuntimeException{
//    public InvalidAgeException(String str){
//          super(str);
//    }
// }

//checked Exception
class InvalidAgeException extends Exception{
   public InvalidAgeException(String str){
         super(str);
   }
}

class Test{
  
   // public static void main(String[] args)  {
    public static void main(String[] args) throws Exception {
          int age = 22;
        if (age > 25) {
            System.out.println("Go ahead and do registration");
        }else{
            // System.out.println("Your age is less come after some years");
          throw  new InvalidAgeException("You are too Young come after 9 years");
        }
    }
}