package in.vi.main.singleton;

public class Singletone {
	private static Singletone instance;
	
	private Singletone() {
		if(instance != null) throw new RuntimeException("you are trying to break singleton pattern");
	}
	
    // lazy single object ie when req then create
	public static Singletone getInstance() {
		
		if(instance == null) {
			synchronized (Singletone.class) {
				
				if(instance == null) {
					instance = new Singletone();
				}
			}
		}
		return instance;
	}
	
	// extra layer of security if you try to get new object from serialization
	public Object readresolveObject() {
		return instance;
	}
	
	// and from cloning
	public Object Clone() {
		return instance;
	}
	
	public void expampeMethod() {
		System.out.println("this is example method in singleton class of which only one object will be created and same object will be used to everywhere");
	}
	
}
