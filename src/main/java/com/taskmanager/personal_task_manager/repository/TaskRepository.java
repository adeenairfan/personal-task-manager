package com.taskmanager.personal_task_manager.repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.taskmanager.personal_task_manager.model.Task;

public class TaskRepository {
	
	private final Map<String, Task> taskStore = new ConcurrentHashMap<>();
	
	public void save(Task task) {                  //creating/updating
		taskStore.put(task.getTaskId(), task);
	}
	
	
	public Task findById(String taskId) {          //reading
		return taskStore.get(taskId);
	}
	
	public Collection<Task> findAll(){
		return taskStore.values();
	}
	
	
	public void delete(String taskId) {            //deleting
		taskStore.remove(taskId);
	}
	
	
	public boolean exists(String taskId) {
		return taskStore.containsKey(taskId);
	}
	
	public void clear() {
		taskStore.clear();
	}

}
