package com.taskmanager.personal_task_manager.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.taskmanager.personal_task_manager.model.Category;

public class CategoryRepository {
	
	private final Map<String, Category> categoryStore = new HashMap<>();
	
	public void save(Category category) {                         //creating/updating
		categoryStore.put(category.getCategoryId(), category);
	}
	
	
	public Category findById(String categoryId) {                 //reading
		return categoryStore.get(categoryId);
	}
	
	public Collection<Category> findAll(){
		return categoryStore.values();
	}

	 
	public void delete(String categoryId) {                      //deleting
		categoryStore.remove(categoryId);
	}
	
	
	public boolean exists(String categoryId) {
		return categoryStore.containsKey(categoryId);
	}
	
	
	public void clear() {
		categoryStore.clear();
	}
}
