package com.apnacollege;

Class display{

        void area()
        {
        System.out.println("default method - area");
        }
        void area(int r)
        {
        float pi = 3.14f;
        float ac = pi * r * r;
        System.out.println("circle = "+ac);
        }
        void area(int b, int h)
        {
        float at = (b*h)/2;
        System.out.println("triangle = "+at);
        }
        void area(float l, float br)
        {
        float ar = l * br;
        System.out.println("rectangle = "+ar);
        }
        }
class MethodOverloading1
{
    public static void main(String[] args)
    {
        display obj=new display();
        obj.area();
        obj.area(14);
        obj.area(8,6);
        obj.area(5.0f,8.5f);
    }
}
