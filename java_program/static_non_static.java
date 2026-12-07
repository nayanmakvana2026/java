class static_non_static
{
	public static void main(String args[])
	{
		 static_non_static obj=new  static_non_static();
		obj.nonstatic1();
		obj.nonstatic2();
	}
	void nonstatic1()
	{
		System.out.println("i am non first nonstatic member");
	}
	void nonstatic2()
	{
		System.out.println("i am second nonstatic member");
	}
}
