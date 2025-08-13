package in.vi.main.observer;

public interface Subject {
	 void subscribe(String name, Observer ob);
	 void unSubscribe(String name);
	 void newVideoUploaded(String title);
}
