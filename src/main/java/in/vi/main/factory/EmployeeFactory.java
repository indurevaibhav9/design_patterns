package in.vi.main.factory;

public class EmployeeFactory {
	public static Employee getEmployee(String type) {
		if(type.trim().equalsIgnoreCase("Android Developer")) {
			return new AndroidDeveloper();
		}
		else if(type.trim().equalsIgnoreCase("FullStack Developer")) {
			return new FullstackDeveloper();
		}
		else if(type.trim().equalsIgnoreCase("AI Developer")) {
			return new AIDeveloper();
		}
		else return null;
	}
}
