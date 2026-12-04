
public class Emp {
	

	//static String  Titile;
	String  Name;
	int Salary;

	//to give name and salary
	void set(String s1,int s2)
	{
	Name=s1;
	Salary=s2;
	}

	//to show or print deatails 

	void get()
	{
	System.out.println(Name);
	System.out.println(Salary);

	}

	public static void main(String...args){
	 Emp e1= new Emp();

	  e1.set("lalu",101);
	 e1.get();
	   e1.set("lal",103);
	 e1.get();
	  

	  
	}
	}


