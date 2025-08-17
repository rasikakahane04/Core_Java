class Student
{
private int age;
private String name;
private int id;
private String clgname;

public int getAge()
{
return this.age;
}
public void setAge(int age)
{
this.age=age;
}

public String getName()
{
return this.name;
}
public void setName(String name)
{
this.name=name;
}

public int getId()
{
return this.id;
}
public void setId(int id)
{
this.id=id;
}

public String getClgname()
{
return this.clgname;
}
public void setClgname(String clgname)
{
this.clgname=clgname;
}
}


class client
{
public static void main(String args[])

{
Student s1=new Student();
s1.setAge(20);
s1.setName("Rasika");
s1.setId(10);
s1.setClgname("AVCOE");

System.out.println("Age="+s1.getAge());
System.out.println("Name="+s1.getName());

System.out.println("Id="+s1.getId());

System.out.println("Clgname="+s1.getClgname());


}
}












