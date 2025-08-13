package in.vi.main.builder;

public class User {
	final private String name;
	final private String email;
	final private int salary;
	
	private User(BuildUser builder) {
		name = builder.name;
		email = builder.email;
		salary = builder.salary;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public int getSalary() {
		return salary;
	}
	
	@Override
	public String toString() {
		return "User [name=" + name + ", email=" + email + ", salary=" + salary + "]";
	}

	static class BuildUser {
		private String name;
		private String email;
		private int salary;
		
		public BuildUser setName(String name) {
			this.name = name;
			return this;
		}
		public BuildUser setEmail(String email) {
			this.email = email;
			return this;
		}
		public BuildUser setSalary(int salary) {
			this.salary = salary;
			return this;
		} 
		
		User build() {
			return new User(this);
		}
	}

	
}
