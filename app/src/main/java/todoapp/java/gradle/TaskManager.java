package todoapp.java.gradle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TaskManager {
	
	private Map<String, Task> taskRegistry = new HashMap<>();
	private Map<String, Subtask> subtaskRegistry = new HashMap<>();
	private Map<String, String> subtaskToTaskRegistry = new HashMap<>();
	
	public String createTask (String title, String parentId) {
		Task newTask = new Task(title, parentId);
		String newTaskId = newTask.getId();
		
		taskRegistry.put(newTaskId, newTask);
		return newTaskId;
	}
	
	public void deleteTask (String targetId) {
		Task targetTask = taskRegistry.get(targetId);
		
		List<String> targetSubtaskIds = targetTask.getSubtaskIds();
		for (String sid : targetSubtaskIds) { deleteSubtask(sid); };
		
		taskRegistry.get(targetTask.getParentId()).removeChildren(targetId);
		List<String> targetChildren = targetTask.getChildren();
		if (targetChildren.size() != 0) {
			for (String childId : targetChildren) {
				taskRegistry.get(childId).removeParent();
			}
		}
		
		taskRegistry.remove(targetId);
	}
	
	public String createSubtask(String sourceTaskId, String title) {
		Subtask newSubtask = new Subtask(title);
		String newSubtaskId = newSubtask.getId();
		
		taskRegistry.get(sourceTaskId).addSubtaskId(newSubtaskId);
		subtaskRegistry.put(newSubtaskId, newSubtask);
		subtaskToTaskRegistry.put(newSubtaskId, sourceTaskId);
		return newSubtaskId;
	}
	
	public void deleteSubtask (String targetSubtaskId) {
		// Remove id reference from parent Task
		String sourceTaskId = subtaskToTaskRegistry.get(targetSubtaskId);
		if (sourceTaskId != null) {
			Task sourceTask = taskRegistry.get(sourceTaskId);
			if (sourceTask != null) {
				sourceTask.removeSubtaskId(targetSubtaskId);
			}
		}
		// Remove object reference from registry map	
		subtaskToTaskRegistry.remove(targetSubtaskId);
		subtaskRegistry.remove(targetSubtaskId);
	}

	public String subdivide (String sourceTaskId, List<String> idsToMove, String newTitle) {
		Task source = taskRegistry.get(sourceTaskId);
		
		String newTaskId = createTask(newTitle, sourceTaskId);
		Task newTask = taskRegistry.get(newTaskId);
		
		source.removeSubtaskId(idsToMove);
		
		for (String sid : idsToMove) {
			newTask.addSubtaskId(sid);
			subtaskToTaskRegistry.put(sid, newTaskId); // update ST-T registry
		}
		
		return newTaskId;
	}
	
	public Task getTask (String id) { return taskRegistry.get(id); }
	
	// Debug
	
	public void printState() {
	    System.out.println("--- Current Manager State ---");
	    System.out.println("Tasks: " + taskRegistry.keySet());
	    System.out.println("Subtasks: " + subtaskRegistry.keySet());
	    System.out.println("Mappings: " + subtaskToTaskRegistry);
	    System.out.println("-----------------------------");
	}
	
}
