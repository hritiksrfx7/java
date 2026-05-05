class Test {
    public static void main(String[] args) {
        // StringBuffer sb = new StringBuffer("Hello");
        // StringBuffer sb2 = new StringBuffer("Hello");
        // System.out.println(sb == sb2);
        // System.out.println(sb.equals(sb2));

        String s = "Hello";
       // System.out.println(s.hashCode());
        String s2 = "Hello";
         StringBuffer sb = new StringBuffer("Welcome");
         System.out.println(sb.hashCode());
        StringBuffer sb2 = new StringBuffer("to Java");
         s = s.concat(s2);
         //System.out.println(s.hashCode());

          sb = sb.append(sb.hashCode());
          sb = sb.append(sb2);
          System.out.println(sb.hashCode());
    }
}