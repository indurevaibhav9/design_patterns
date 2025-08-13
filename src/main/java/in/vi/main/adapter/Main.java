package in.vi.main.adapter;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		AppleCharger appleCharger = new AppleChargerCompany();
		AppleCharger appleCharger = new ChargerAdapter(new AndroidChargerCompany());
		
		Iphone13 iphone = new Iphone13(appleCharger);
		iphone.charge(); 
		
		
		// similar way you can create adapter for 
		AndroidCharger androidCharger = new ChargerAdapter(new AppleChargerCompany());
		
	}

}
