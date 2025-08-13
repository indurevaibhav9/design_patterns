package in.vi.main.iterator;

import java.util.List;

public class MyUserListIteratorImpl implements MyIterator{

	int length;
	int position;
	List<User> list;
	
	public MyUserListIteratorImpl(List<User> list) {
		// TODO Auto-generated constructor stub
		this.list = list;
		this.length = list.size();
		this.position = 0;
	}
	@Override
	public Boolean hasNext() {
		// TODO Auto-generated method stub
		if(position < length) return true;
		return false;
	}

	@Override
	public Object next() {
		// TODO Auto-generated method stub
		User user =  list.get(position);
		position += 1;
		return user;
	}

}
