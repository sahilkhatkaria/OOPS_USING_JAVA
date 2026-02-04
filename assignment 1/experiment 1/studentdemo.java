class Student
{
    int roll;
    int age;
    String name;

    // Parameterized Constructor
    Student(int roll, int age, String name)
    {
        this.roll = roll;
        this.age = age;
        this.name = name;
    }

    void display()
    {
        System.out.printf("Name is %s, Age is %d, Roll number is %d%n", name, age, roll);
    }
}

public class studentdemo
{
    public static void main(String[] args)
    {
        Student rahul = new Student(11, 10, "Rahul");
        rahul.display();
    }
}
