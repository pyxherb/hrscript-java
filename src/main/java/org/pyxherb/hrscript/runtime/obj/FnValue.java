package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.interpreter.Instruction;
import org.pyxherb.hrscript.runtime.type.Type;

public class FnValue extends MemberValue {
	public Type paramTypes;
	public Type returnType;
	public Instruction[] body;

	public FnValue() {
		super(Kind.Fn);
	}
}
