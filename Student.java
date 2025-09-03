public class Student
{
	private int id;
	private String name;
	private String email;
	private Database connection;

	public Student(int id, String name, String email, Database connection)
	{
		this.id = id;
		this.name = name;
		this.email = email;
		this.connection = connection;
	}

	public int getId()
	{
		return this.id;
	}

	public String getName()
	{
		return this.name;
	}

	public void setName(String newName)
	{
		this.connection.update("UPDATE username = '"+newName+"' FROM user_tbl WHERE user_id = "+this.id);
		this.name = newName;
	}

	public void deleteAccount()
	{
		this.connection.delete("DELETE FROM user_tbl WHERE user_id = "+this.id);
	}

}
