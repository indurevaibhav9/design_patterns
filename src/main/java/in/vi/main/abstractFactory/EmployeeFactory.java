package in.vi.main.abstractFactory;

public class EmployeeFactory {
	public static Employee getEmployee(EmployeeAbstractFactory factory) {
		return factory.createEmployee();
	}
}
