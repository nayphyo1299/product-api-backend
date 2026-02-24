package com.jdc.np.api;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jdc.np.api.inputs.SaleDetailForm;
import com.jdc.np.api.inputs.SaleForm;
import com.jdc.np.api.inputs.search.SearchSaleForm;
import com.jdc.np.api.outputs.SelectSaleDetail;
import com.jdc.np.model.services.SaleService;
import com.jdc.np.utils.ModificationResult;

/**
 * SaleApi
 *
 * @author MKT
 * @created Jan 12, 2026
 * @project product-api
 */

@RestController
@RequestMapping("member/sales")
public class SaleApi {
	
	@Autowired
	private SaleService service;
	
	@GetMapping
	List<SelectSaleDetail> findBy(@RequestBody SearchSaleForm form){
		return service.findByIsActiveSaleDetail();
	}
	
	@GetMapping("/add")
	void add(@RequestBody SaleDetailForm form){
		 service.addSaleDetail(form);
	}
	
	
	@PostMapping
	ModificationResult<UUID> update(@RequestParam(required = false) UUID id,@Validated @RequestBody SaleForm form){
		return service.update(id,form);
	}
	
}
