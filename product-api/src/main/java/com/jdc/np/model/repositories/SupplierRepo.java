package com.jdc.np.model.repositories;

import java.util.List;

import com.jdc.np.model.entities.Supplier;

public interface SupplierRepo extends BaseRepo<Supplier, Integer>{

	List<Supplier> findSupplierByNameLikeIgnoreCase(String name);

}
