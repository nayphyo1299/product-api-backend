package com.jdc.np.model.repositories;

import java.util.List;

import com.jdc.np.model.entities.Category;

public interface CategoryRepo extends BaseRepo<Category, Integer> {
	List<Category> findByNameLikeIgnoreCaseAndIsActiveTrue(String name);



}
