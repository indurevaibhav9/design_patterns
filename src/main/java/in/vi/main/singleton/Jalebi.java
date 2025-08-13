package in.vi.main.singleton;

import javax.management.RuntimeErrorException;

public class Jalebi {
	private static Jalebi egarObject = new Jalebi();
	
	private Jalebi() {
		if(egarObject != null) throw new RuntimeErrorException(null, "you are trying to break singleton pattern");
	}
	
	public static Jalebi getJalebi() {
		return egarObject;
	}
}
