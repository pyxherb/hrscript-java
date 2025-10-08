package org.pyxherb.hrscript.runtime.type;

import org.pyxherb.hrscript.runtime.obj.TypeDefValue;

public class CustomType extends Type {
	public TypeDefValue typeDef;

	@Override
	public boolean equals(Object rhs) {
		if(rhs instanceof CustomType r) {
			return typeDef == r.typeDef;
		}
		return false;
	}
}
