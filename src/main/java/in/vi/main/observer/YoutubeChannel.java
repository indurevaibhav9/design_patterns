package in.vi.main.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class YoutubeChannel implements Subject {

	private final String name;
	private List<Observer> subscribers = new ArrayList<>();
	private Map<String, Observer> toUnsub = new HashMap<>();
	
	public YoutubeChannel(String name) {
		this.name = name;
	}

	
	@Override
	public void subscribe(String name, Observer ob) {
		// TODO Auto-generated method stub
		subscribers.add(ob);
		toUnsub.put(name, ob);
	}

	

	@Override
	public void unSubscribe(String name) {
		
	    subscribers.remove(toUnsub.get(name));
	}


	@Override
	public String toString() {
		return "YoutubeChannel [name=" + name + ", subscribers=" + subscribers + "]";
	}

	@Override 
	public void newVideoUploaded(String title) {
		// TODO Auto-generated method stub
		for(Observer ob : subscribers) {
			ob.notified(name, title);
		}
	}
	
}
