package com.jdc.np.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jdc.np.api.inputs.SizeForm;
import com.jdc.np.model.entities.Size;
import com.jdc.np.model.services.SizeService;
import com.jdc.np.utils.ModificationResult;

@RestController
@RequestMapping("admin/sizes")
public class SizeApi {

	@Autowired
	private SizeService service;
	
	@GetMapping
	List<Size> findAll(){
		return service.findByIsActive();
	}
	
	@GetMapping("{id}")
	Size findById(@PathVariable Integer id) {
		return service.findById(id);
	}
	
	@PostMapping
	ModificationResult<Integer>save(@Validated @RequestBody SizeForm size){
		return service.save(size);
	}
	
	@PutMapping("{id}")
	ModificationResult<Integer> update(@PathVariable Integer id, @RequestBody SizeForm form ){
		return service.update(id,form);
	}
}
