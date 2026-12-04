class EmployeeDriver
{
    public static void main(String[] args)
    {
        Employee e1 = new Employee();
        e1.name = "Harsh" ;
        e1.salary = 100000 ;
        e1.role = "Software Developer" ;

        Employee e2 = new Employee();
        e2.name = "Ameya" ;
        e2.salary = 99999 ;
        e2.role = "Front End Developer" ;

        Employee e3 = new Employee();
        e3.name = "Yash" ;
        e3.salary = 50000 ;
        e3.role = "Cloud Engineer" ;

        System.out.println(e1.company);
        e1.showEmployeeRole();
        e1.showEmployeeSalary();
        e2.showEmployeeRole();
        e2.showEmployeeSalary();
        e3.showEmployeeRole();
        e3.showEmployeeSalary();
    }
}