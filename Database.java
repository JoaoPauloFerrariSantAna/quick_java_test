public abstract class Database
{
	final String host;
	final String port;
	final String user;
	final String password;

	public Database()
	{
		this.host = "localhost";
		this.port = "12080";
		this.user = "root";
		this.password = "abc123";
	}

	public abstract void update(String query);
	public abstract void delete(String query);
}
