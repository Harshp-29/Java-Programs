class Student
{
    String name;
    int age;
    int rollNo;

    void study()
    {
        System.out.println(name + " is studying");
    }

    void attendClass()
    {
        System.out.println(name + " is attending class");
    }

    public static void main(String[] args)
    {
        Student s1 = new Student();

        s1.name = "Harsh";
        s1.age = 22;
        s1.rollNo = 101;

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNo);

        s1.study();
        s1.attendClass();
    }
}