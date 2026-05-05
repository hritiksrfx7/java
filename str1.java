class Test1{
    public static void main(String[] args) {
        String s1 = "Welcome to Strings";
        System.out.println(s1);
        String s2 = "cybrom";
        String s3 = "cybrom";
        String s4 = new String("Hello");
        String s5 = new String("Hello");
        System.out.println(s2==s3);
        System.out.println(s2.equals(s3));
        System.out.println(s4==s5);
        System.out.println(s4.equals(s5));

    }
}