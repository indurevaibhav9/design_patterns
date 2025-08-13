package in.vi.main.iterator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManagement {
	private List<User> list ;
	private Map<Integer, User> mp;
	
	public UserManagement() {
		// TODO Auto-generated constructor stub
		list = new ArrayList<>();
		mp = new HashMap<>();
	}
	public void addUser(User user) {
		list.add(user);
		mp.put(mp.size(), user);
	}
	
	public void removeUser(User user) {
		list.remove(user);
		mp.remove(user);
	}
	
	public MyIterator getListIterator() {
		return new MyUserListIteratorImpl(list);
	}
	
	public MyIterator getMapIterator() {
		return new MyUserMapIteratorImpl(mp);
	}

}
