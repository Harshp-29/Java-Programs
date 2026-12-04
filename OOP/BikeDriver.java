class BikeDriver
{
    public static void main(String[] args)
    {
        Bike b1 = new Bike();

        b1.brand = "Royal Enfield" ;
        b1.model = "Gorilla 450" ; 
        b1.cc = 452.00 ;
        b1.price = 350000.00 ;
        b1.topSpeed = 140 ;
        b1.milege = 30 ;
        b1.fuel = "Petrol" ;

        b1.showModel();
        b1.showMilege();
        b1.showPrice();

        System.out.println("-------------------");

        Bike b2 = new Bike();
        b2.showBikeDetails();
    }
}