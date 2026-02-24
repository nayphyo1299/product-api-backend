package com.jdc.np.api.inputs;

import com.jdc.np.model.entities.Supplier;

public record SupplierForm (
		String name
		){

	public Supplier entity(Supplier supplier) {
		supplier.setName(name);
		return supplier;
	}

}
