package in.vi.main.prototype;

public class NetworkConnection implements Cloneable {
	private String ip ;
	private String bigData;
	
	public void setIp(String ip) {
		this.ip = ip;
	}
	
	public void loadBigData() {
		bigData = "this is big data";
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public String toString() {
		return "NetworkConnection [ip=" + ip + ", bigData=" + bigData + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		return super.clone();
	}
	
	
	
	
}
