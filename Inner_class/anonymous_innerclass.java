class Employee
{
	int emp_id;
	String emp_name;
	String emp_designation;
	String emp_salary;

	void calculate_salary()
	{
		System.out.println("Employee Salary");
	}
}

class Sample
{
	public static void main(String args[])
	{
		Employee shlok=new Employee()
		{
			void calculate_salary()
			{
				System.out.println("Anonymous Calculate Salary");
			}
		};
		shlok.calculate_salary();
	}
}