package in.vi.main.builder;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		User user1 = new  User.BuildUser().setEmail("v2@gmail.com").setName("xyz").setSalary(100000).build();
		System.out.println(user1);
	}

}
