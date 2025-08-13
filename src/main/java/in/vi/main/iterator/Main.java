package in.vi.main.iterator;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UserManagement um = new UserManagement();
		User user1 = new User();
		user1.setEmail("v@gmail.com");
		user1.setName("Vaibhav");
		
		um.addUser(user1);
		um.addUser(new User());
		um.removeUser(user1);
		
		
		MyIterator iterator = um.getListIterator();
		
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		MyIterator iterator2 = um.getMapIterator();
		while(iterator2.hasNext()) {
			System.out.println(iterator2.next());
		}
	}

}
