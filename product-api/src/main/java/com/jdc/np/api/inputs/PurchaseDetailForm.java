package com.jdc.np.api.inputs;

import com.jdc.np.model.entities.ProductPrice;
import com.jdc.np.model.entities.Purchase;
import com.jdc.np.model.entities.PurchaseDetail;
import com.jdc.np.model.entities.PurchaseDetailPk;

public record PurchaseDetailForm(
		Purchase purchase,
		ProductPrice productPrice,
		Integer qty
		) {

	public PurchaseDetail entity() {
		
		var pk = new PurchaseDetailPk();
		pk.setPurchaseId(purchase.getId());
		pk.setProductPriceId(productPrice.getId());
		
		var detail = new PurchaseDetail();		
		detail.setId(pk);
		detail.setQty(qty);
		
		return detail;
	}

}
