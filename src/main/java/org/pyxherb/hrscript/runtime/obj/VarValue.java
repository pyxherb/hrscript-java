package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.type.Type;

public class VarValue extends MemberValue {
	public Type type;
	public Value value;

	public VarValue() {
		super(Kind.Var);
	}
}
