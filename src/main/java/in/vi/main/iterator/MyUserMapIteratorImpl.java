package in.vi.main.iterator;

import java.util.Map;

public class MyUserMapIteratorImpl implements MyIterator {

	int length;
	int pos;
	Map<Integer, User> mp;
	
	public MyUserMapIteratorImpl(Map<Integer, User> mp) {
		// TODO Auto-generated constructor stub
		this.mp = mp;
		this.length = mp.size();
		this.pos = 0;
	}
	@Override
	public Boolean hasNext() {
		if(pos < length) return true;
		return false;
	}

	@Override
	public Object next() {
		// TODO Auto-generated method stub
		Object obj = mp.get(pos);
		pos++;
		return obj;
	}

}
