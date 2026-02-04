class Area
{
    // Method 1
    int area(int len, int breadth)
    {
        return len * breadth;
    }

    // Overloaded Method 2
    int area(int len, int breadth, int pi)
    {
        return pi * len * breadth;
    }
}

public class AreaDemo
{
    public static void main(String[] args)
    {
        Area obj = new Area();

        int rectangleArea = obj.area(5, 10);
        int scaledArea = obj.area(5, 10, 3);

        System.out.println("Area (len * breadth) = " + rectangleArea);
        System.out.println("Area (pi * len * breadth) = " + scaledArea);
    }
}
