package com.jdc.np.api.inputs;

import com.jdc.np.model.entities.Size;

public record SizeForm(
		String name
		) {

	public Size entity(Size size) {
		size.setName(name);
		return size;
	}

}
