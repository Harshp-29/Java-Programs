class Mobile
{
    // Attributes
    String brand;
    String color;
    int price;
    int battery;

    // Actions
    void makeCall()
    {
        System.out.println("Making a call");
    }

    void sendMessage()
    {
        System.out.println("Sending message");
    }

    void displayDetails()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("Battery: " + battery);
    }

    public static void main(String[] args)
    {
        Mobile m1 = new Mobile();

        m1.brand = "Apple";
        m1.color = "Black";
        m1.price = 70000;
        m1.battery = 90;

        m1.displayDetails();
        m1.makeCall();
        m1.sendMessage();
    }
}