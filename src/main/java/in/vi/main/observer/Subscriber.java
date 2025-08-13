package in.vi.main.observer;

public class Subscriber implements Observer{

	String subName ;
	@Override
	public void notified(String name, String title) {
		// TODO Auto-generated method stub
		System.out.println("Hello " + subName + " New video uploaded by " + name + " : "+ title);
	}
	public Subscriber(String subName) {
		super();
		this.subName = subName;
	}

	
	
}
