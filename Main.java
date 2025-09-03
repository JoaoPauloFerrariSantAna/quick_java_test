import java.util.Random;

public class Main
{
	public static void main(String[] args)
	{
		final int STUDENTS_AMOUNT = 100;
		final Random idGenerator = new Random();

		// it makes sense to use an array than a list
		// since we have a shit-ton of students and this is not real life
		// so i don't need to mind
		Student[] students = new Student[STUDENTS_AMOUNT];

		// JVM initializes with 0
		int userId;

		for(int i = 0; i < STUDENTS_AMOUNT; ++i)
		{
			userId = Math.abs(idGenerator.nextInt() / 10000000);
			students[i] = new Student(userId, "user"+userId, "john@gmail.com", new Mysql());
		}

		for(int i = 0; i < STUDENTS_AMOUNT; ++i)
		{
			System.out.println(students[i].getName());
			students[i].setName("NewUser"+i*0.5F);
			System.out.println(students[i].getName());
		}
	}
}
