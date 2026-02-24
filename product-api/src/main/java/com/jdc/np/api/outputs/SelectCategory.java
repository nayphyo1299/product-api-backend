package com.jdc.np.api.outputs;

import com.jdc.np.model.entities.Category;

public record SelectCategory(
		int id,
		String name,
		Category subCategory,
//		List<Product> products,
		boolean isActive
		){

	public static SelectCategory from(Category c) {
		return new SelectCategory(c.getId(),
				c.getName(),
				c.getCategory(),
//				c.getProducts(),
				c.isActive());
	}

}
