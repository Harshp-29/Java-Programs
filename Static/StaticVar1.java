class staticVar1{
    static int x;

    public static void main(String[] args)
    {
        System.out.println(x);
        demo();
        x = 10 ;
        System.out.println(x);
    }
    public static void demo()
    {
        System.out.println(x);
        x = 99;
        System.out.println(x);
    }
}