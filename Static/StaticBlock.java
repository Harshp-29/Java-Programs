class StaticBlock{

    static
    {
        System.out.println("From static block 1");
    }
    static
    {
        System.out.println("From static block 2");
    }
    static
    {
        System.out.println("From static block 3");
    } 
    
    public static void main(String[] args)
    {
        System.out.println("From main()");
    }
    
    static
    {
        System.out.println("From static block 4");
    } 
    static
    {
        System.out.println("From static block 5");
    }

}