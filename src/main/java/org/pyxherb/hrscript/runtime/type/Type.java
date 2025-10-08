package org.pyxherb.hrscript.runtime.type;

public class Type {
	enum TypeId {
		Void,
		Any,
		Int,
		Long,
		Float,
		Double,
		Boolean,
		String,
		Custom,
	}

	public TypeId typeId;

	@Override
	public boolean equals(Object rhs) {
		if(rhs instanceof Type r) {
			return typeId == r.typeId;
		}
		return false;
	}
}
