package in.vi.main.deepCopyInPrototypeDP;

import java.util.ArrayList;
import java.util.List;

public class NetworkConnection implements Cloneable {
	private String ip ;
	private String bigData;
	private List<Integer> userIds;
	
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

	public List<Integer> getUserIds() {
		return userIds;
	}

	public void setUserIds(List<Integer> userIds) {
		this.userIds = userIds;
	}

	@Override
	public String toString() {
		return "NetworkConnection [ip=" + ip + ", bigData=" + bigData + ", userIds=" + userIds + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		NetworkConnection netCon = new NetworkConnection();
		netCon.ip = this.ip;
		netCon.bigData = this.bigData;
		List<Integer> list = new ArrayList<>();
		for(Integer i : this.userIds) {
			list.add(i);
		}
		netCon.userIds = list;
		return netCon;
	}
	
	
	
	
}

