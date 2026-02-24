package com.jdc.np.api.inputs.search;

import java.util.ArrayList;

import org.springframework.util.StringUtils;

import com.jdc.np.model.entities.Category_;
import com.jdc.np.model.entities.Product_;
import com.jdc.np.model.entities.Product;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SearchProductForm {
	
	private Boolean isActive;
	private String keyword;
	
	

	public  Predicate[] where(CriteriaBuilder cb, Root<Product> root) {
		var params = new ArrayList<Predicate>();
		
		if(StringUtils.hasLength(keyword)) {
			params.add(
					cb.or(
					cb.like(cb.lower(root.get(Product_.name)), keyword.toLowerCase().concat("%")),
					cb.equal(root.get(Product_.category).get(Category_.name), keyword)));
		}		

		return params.toArray( s -> new Predicate[s]);
	}
}
