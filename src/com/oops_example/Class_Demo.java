package com.oops_example;

public class Class_Demo {
int age;
String name;
public  Class_Demo()
{
	System.err.println("Default");
}
public Class_Demo(int age ,String name)
{
	this.age=age;
	this.name=name;
	
}
public void show()
{
	System.out.println("Age:::"+age+":Name::"+name);
}
public static void main(String[] args) {
		// TODO Auto-generated method stub
	Class_Demo onj1=new Class_Demo();// default cons
	Class_Demo obj2=new Class_Demo(20,"ravi");//parameter cons
	obj2.show();//calling show method
	
	}

}
