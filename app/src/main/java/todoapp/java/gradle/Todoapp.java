package todoapp.java.gradle;

import java.util.ArrayList;
import java.util.List;

public class Todoapp {

	public static void main (String[] args) {
		
		// Setup
		TaskManager tm = new TaskManager();
		
		// Lifecycle
		System.out.println("1. Lifecycle test");
		
		String task1 = tm.createTask("Task 1", null);
		tm.createSubtask(task1, "Subtask a");
		tm.createSubtask(task1, "Subtask b");
		tm.createSubtask(task1, "Subtask c");
		tm.createSubtask(task1, "Subtask d");
		
		tm.printState();
		System.out.println("");
		
		// Subdivide
		System.out.println("2. Subdivide test");
		
		// pick up 2 subtask ids out of 4
		List<String> idsToMove = tm.getTask(task1).getSubtaskIds();
		idsToMove.remove(0);
		idsToMove.remove(0);
		
		System.out.println("Moving subtask ids: " + idsToMove);
		String task2 = tm.subdivide(task1, idsToMove, task1);
		
		System.out.println("Source Task Id : " + task1);
		System.out.println("New Task Id : " + task2);
		
		tm.printState();
		System.out.println("");
		
		// Deletion
		System.out.println("3. Deletion");
		
		String sidToDelete = tm.getTask(task1).getSubtaskIds().getFirst();
		System.out.println("Deleting Subtask Id: " + sidToDelete);
		tm.deleteSubtask(sidToDelete);
		tm.printState();
		System.out.println("");
		
		System.out.println("Deleting Task Id: " + task2);
		tm.deleteTask(task2);
		tm.printState();
		System.out.println("");
		
		// Edge Cases
		System.out.println("4. Edge Cases");
		System.out.println("Delete invalid Task/Subtask ID");
		
		System.out.println("Subdivide list of ID where one id isn't valid or belongs to source task");
		
		System.out.println("Create task from invalid parent id");
		
		System.out.println("Create subtask from invalid source task id");
	}
}
