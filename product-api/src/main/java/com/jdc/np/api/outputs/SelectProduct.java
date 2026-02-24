package com.jdc.np.api.outputs;

import com.jdc.np.model.entities.Product_;
import com.jdc.np.model.entities.Category;
import com.jdc.np.model.entities.Product;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public record SelectProduct(
		Integer id,
		String name,
		Category category,
		boolean isActive
		) {

	public static SelectProduct from(Product p) {
		return new SelectProduct(p.getId(), p.getName(), p.getCategory(),p.isActive());
	}

	public static void select(CriteriaBuilder cb,CriteriaQuery<SelectProduct> cq, Root<Product> root) {
		cq.select(
				cb.construct(
						SelectProduct.class,
						root.get(Product_.id),
						root.get(Product_.name),
						root.get(Product_.category),
						root.get(Product_.isActive)
						)
				);
	}

}
