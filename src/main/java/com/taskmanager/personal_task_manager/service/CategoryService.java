package com.taskmanager.personal_task_manager.service;

import java.util.List;
import java.util.stream.Collectors;

import com.taskmanager.personal_task_manager.model.Category;
import com.taskmanager.personal_task_manager.repository.CategoryRepository;

public class CategoryService {
	
	private final CategoryRepository categoryRepository;
	
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}
	
	public void createCategory(Category category) {
		categoryRepository.save(category);
	}
	
	public Category getCategoryById(String categoryId) {
		 return categoryRepository.findById(categoryId);
	}
	
	public List<Category> getAllCategories(){
		return categoryRepository.findAll().stream().collect(Collectors.toList());
	}
	
	public void deleteCategory(String categoryId) {
		categoryRepository.delete(categoryId);
	}

}
