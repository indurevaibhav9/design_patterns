package in.vi.main.abstractFactory;

public class CreateWebDev extends EmployeeAbstractFactory {

	@Override
	public  Employee createEmployee() {
		// TODO Auto-generated method stub
		return new WebDeveloper();
	}

}
