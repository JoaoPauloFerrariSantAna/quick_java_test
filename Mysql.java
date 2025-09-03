public class Mysql extends Database
{
	public Mysql()
	{
		super();
	}

	public void update(String query)
	{
		System.out.println("Updating data: "+query);
	}

	public void delete(String query)
	{
		System.out.println("Deleting data: "+query);
	}
}
