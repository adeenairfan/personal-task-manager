package com.taskmanager.personal_task_manager.service;

import com.taskmanager.personal_task_manager.model.Category;
import com.taskmanager.personal_task_manager.repository.CategoryRepository;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.UUID;

public class CategoryServiceTest {

    private CategoryService categoryService;

    @BeforeMethod
    public void setUp() {
        categoryService = new CategoryService(new CategoryRepository());
    }

    @Test
    public void testCreateAndRetrieveCategory() {
        Category category = new Category(UUID.randomUUID().toString(), "Health", "Health tasks");
        categoryService.createCategory(category);

        Category fetched = categoryService.getCategoryById(category.getCategoryId());
        Assert.assertEquals(fetched.getName(), "Health");
    }

    @Test
    public void testListCategories() {
        Category category1 = new Category(UUID.randomUUID().toString(), "Work", "Work tasks");
        Category category2 = new Category(UUID.randomUUID().toString(), "Personal", "Personal tasks");

        categoryService.createCategory(category1);
        categoryService.createCategory(category2);

        List<Category> categories = categoryService.getAllCategories();
        Assert.assertEquals(categories.size(), 2);
    }
}
