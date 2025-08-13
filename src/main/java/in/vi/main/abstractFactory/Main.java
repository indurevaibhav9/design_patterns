package in.vi.main.abstractFactory;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeAbstractFactory factory;
		Employee emp;
		
		for(int i = 0;i<4;i++) {
			factory =  new CreateWebDev();
			emp = EmployeeFactory.getEmployee(factory);
			factory = new CreateAndroidDev();
			emp = EmployeeFactory.getEmployee(factory);
		}
	 
	}	

}
