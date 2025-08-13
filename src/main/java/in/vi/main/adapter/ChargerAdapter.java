package in.vi.main.adapter;

public class ChargerAdapter implements AppleCharger, AndroidCharger {

	AndroidCharger charger;
	
	public ChargerAdapter(AndroidCharger charger) {
		// TODO Auto-generated constructor stub
		this.charger = charger;
	}
	
	@Override
	public void chargeIphone() {
		// TODO Auto-generated method stub
		charger.chargeAdnroid();
	}

	// -------------------------------------------------------------
	
	AppleCharger charger2;
	public ChargerAdapter(AppleCharger charger) {
		this.charger2 = charger;
	}
	@Override
	public void chargeAdnroid() {
		// TODO Auto-generated method stub
		charger2.chargeIphone();
	}

}
