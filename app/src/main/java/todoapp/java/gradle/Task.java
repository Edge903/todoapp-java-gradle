package todoapp.java.gradle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class Task {
	
	private final String id;
	
	private String title, description;
	private List<String> subtaskIds;
	
	private String parentId = null;
	private List<String> children;
	
	public Task (String title, String parentId) {
		this.id = java.util.UUID.randomUUID().toString();
		this.title = title;
		subtaskIds = new ArrayList<String>();
		
		children = new ArrayList<String>();
		if (parentId != null) this.parentId = parentId;
	}
	
	public String getId () { return this.id; }
	
	public void setTitle (String text) { this.title = text; }
	public String getTitle () { return this.title; }
	
	public void setDescription (String text) { this.description = text; }
	public String getDescription () { return this.description; }
	
	public List<String> getSubtaskIds () { return new ArrayList<String>(this.subtaskIds); }
	public void addSubtaskId (String id) { this.subtaskIds.add(id); }
	public void removeSubtaskId (String id) { this.subtaskIds.remove(id); }
	public void removeSubtaskId (List<String> ids) { this.subtaskIds.removeAll(ids); }
	
	public String getParentId () { return parentId; }
	public List<String> getChildren () { return children; }
	public void setParent (String id) { this.parentId = id; }
	public void removeParent () { this.parentId = null; }
	public void addChildren (String id) { this.children.add(id); }
	public void removeChildren (String id) { this.children.remove(id); }

//	public List<String> extractSubtasksById (List<String> subtaskIdsToMove) {
//		List<String> extractedSubtasks = new ArrayList<>();
//		
//		Iterator<String> it = this.subtaskids.iterator();
//		while (it.hasNext()) {
//			String sid = it.next();
//			if (subtaskIdsToMove.contains(sid)) {
//				extractedSubtasks.add(sid);
//				it.remove();
//			}
//		}
//		
//		return extractedSubtasks;
//	}
	
	
}
