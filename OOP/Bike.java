class Bike
{
    String brand;
    String model;
    double cc;
    double price;
    int topSpeed;
    int milege;
    String fuel;

    public void showBikeDetails()
    {
        System.out.println("Brand : "+brand);
        System.out.println("Model : "+model);
        System.out.println("Engiene CC : "+cc);
        System.out.println("Price : "+price);
        System.out.println("Top Speed : "+topSpeed);
        System.out.println("Milege : "+milege);
        System.out.println("Fuel : "+fuel);
    }

    public void showModel()
    {
        System.out.println("Model : "+model);
    }

    public void showPrice()
    {
    System.out.println("Price : "+price);
    }

    public void showMilege()
    {
        System.out.println("Milege : "+milege);
    }
}