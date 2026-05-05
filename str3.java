class Test{
    public static void main(String[] args) {
        String s  = "Welcome to JAVA";
        System.out.println(s.length());
          System.out.println(s.charAt(6));
           System.out.println(s.substring(2,5));
           System.out.println(s.toLowerCase());
           System.out.println(s.toUpperCase());

           String s2 = "     Welcome to JAVA       ";
           System.out.println(s2.length());
           System.out.println(s2.trim().length());
           System.out.println(s2.replace( "Welcome","rdrcr"));
    }
}