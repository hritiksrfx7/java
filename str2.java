class Test2{
    public static void main(String[] args) {
        String s1 = "Hello";
        System.out.println(s1.hashCode());
        System.out.println(s1);
        String s2 = "World";
        s1 = s1.concat(s2);
        System.out.println(s1);
           System.out.println(s1.hashCode());
    }
}