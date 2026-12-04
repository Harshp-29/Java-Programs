class Employee
{
    String company = "TCS" ; 
    String name ;
    double salary ;
    String role ;

    public void showEmployeeDetails()
    {
    System.out.println("Company : "+company); 
    System.out.println("Name : "+name); 
    System.out.println("Salary : "+salary); 
    System.out.println("Role : "+role); 
    }

    public void showEmployeeRole()
    {
    System.out.println("Role : "+role); 
    }

    public void showEmployeeSalary()
    {
    System.out.println("Salary : "+salary);
    }
}