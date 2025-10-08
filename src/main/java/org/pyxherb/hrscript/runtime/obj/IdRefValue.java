package org.pyxherb.hrscript.runtime.obj;

public class IdRefValue extends Value {
	public String name;

	public IdRefValue() {
		super(Kind.IdRef);
	}
}
