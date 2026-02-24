package com.jdc.np.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jdc.np.api.inputs.PurchaseForm;
import com.jdc.np.api.outputs.SelectPurchase;
import com.jdc.np.api.outputs.SelectPurchaseDetail;
import com.jdc.np.model.services.PurchaseService;
import com.jdc.np.utils.ModificationResult;

@RestController
@RequestMapping("admin/purchases")
public class PurchaseApi {

	@Autowired
	private PurchaseService service;
	
	@GetMapping
	List<SelectPurchaseDetail> findAll(){
		return service.findByIsActiveDetail();
	}
	
	@GetMapping("{id}")
	SelectPurchase findById(@PathVariable Integer id) {
		return service.findById(id);
	}
	
	@PostMapping
	ModificationResult<Integer> update(@RequestParam(required = false) Integer id,@Validated @RequestBody PurchaseForm form){
		return service.update(id,form);
	}
}
