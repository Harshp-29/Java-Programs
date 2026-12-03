class LaptopDriver
{
    public static void main(String[] args)
    {
        Laptop l1 = new Laptop();

        l1.brand = "HP";
        l1.price = 99999.00;
        l1.model = "Victus";
        l1.ram = 16;
        l1.rom = 512;

        System.out.println(l1);
        System.out.println("Brand : "+l1.brand);
        System.out.println("Price : "+l1.price);
        System.out.println("Model : "+l1.model); 
        System.out.println("Ram : "+l1.ram);
        System.out.println("Rom : "+l1.rom);

        System.out.println("-----------------------");
        Laptop l2 = new Laptop();

        l2.brand = "Apple";
        l2.price = 109990.00;
        l2.model = "Mac Air M2 pro";
        l2.ram = 32;
        l2.rom = 1024;

        System.out.println(l2);
        System.out.println("Brand : "+l2.brand);
        System.out.println("Price : "+l2.price);
        System.out.println("Model : "+l2.model); 
        System.out.println("Ram : "+l2.ram);
        System.out.println("Rom : "+l2.rom);
    }
}