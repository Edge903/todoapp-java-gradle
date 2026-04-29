package todoapp.java.gradle;

public class Subtask {
	
	private final String id;
	
	private String title;
	private int progressNow = 0;
	private int progressMax = 100;
	
	public Subtask (String title) {
		this.id = java.util.UUID.randomUUID().toString();
		this.title = title;
	}
	
	public String getId () {
		return id;
	}

}
