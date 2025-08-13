package in.vi.main.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Main {

	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		// TODO Auto-generated method stub
		// lazy way
		Singletone object1 = Singletone.getInstance();
		Singletone object2 = Singletone.getInstance();
		System.out.println("hashcodes = "+ object1.hashCode() + "  , " + object2.hashCode());
		object1.expampeMethod();
		
		// get jilebi eagar way (not lazy way)
		Jalebi obj1 = Jalebi.getJalebi();
		Jalebi obj2 = Jalebi.getJalebi();
//		System.out.println("hashcodes : " + obj1.hashCode() + " , " + obj2.hashCode());
		
		
//		 breaking singleton class
		// 1 using if condition in constructor of singleton class
		try {
			Constructor<Singletone> constructor = Singletone.class.getDeclaredConstructor();
			constructor.setAccessible(true);
			Singletone newObj = constructor.newInstance();
			System.out.println("new obj = "+ newObj.hashCode());
		}catch(Exception e) {
			System.out.println(e.getCause().getMessage());
			System.out.println("not possible due to if condition in constructor");
		}
		
		
		// 2 using enum 
		usingEnum o1 = usingEnum.INSTANCE;
		o1.test();
	}

}
