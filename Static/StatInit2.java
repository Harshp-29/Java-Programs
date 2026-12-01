class StatInit2
{
    static int x = StatInit1.a;

    static
    {
        System.out.println("From static block of StatInit3");
    }

    public static void main(String[] args)
    {
        StatInit1.test();
        StatInit1.main(null);
    }
}
