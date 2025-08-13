package in.vi.main.deepCopyInPrototypeDP;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		NetworkConnection netCon = new NetworkConnection();
		netCon.setIp("10.0.0.1");
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		
		netCon.setUserIds(list);
		netCon.loadBigData();
		
		
		// now lets create copyies of the object
		NetworkConnection netCon2 = (NetworkConnection) netCon.clone();
		NetworkConnection netCon3 = (NetworkConnection) netCon.clone();
		
		netCon.getUserIds().remove(0);
		netCon.setIp("20.0.0.1");
		System.out.println(netCon);
		
		
		System.out.println(netCon2);
		System.out.println(netCon3);
		
		
		
	}

}
