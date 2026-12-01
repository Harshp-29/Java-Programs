class StatInit1
{
    static int a = 10;

    static
    {
        a = 10;
        System.out.println("From statInit1 class");
    }

    public static void main(String[] args)
    {
        System.out.println(a);
    }

    public static void test()
    {
        System.out.println("From test() of StatInit1");
    }
}
