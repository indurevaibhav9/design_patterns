package in.vi.main.prototype;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NetworkConnection netCon = new NetworkConnection();
		netCon.setIp("10.1.0.20");
		netCon.loadBigData();
		System.out.println(netCon);
		
		// now we want another object
		
		try {
			NetworkConnection netCon2 = (NetworkConnection) netCon.clone(); // this is shallow copy ie new object will be created and
			 // all the primitive data member will get coppied but reference variable will have same reference,
			// ie lets say student object also there in NetworkConnection class then that same reference will get coppeid
			System.out.println(netCon2);
		} catch (CloneNotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
