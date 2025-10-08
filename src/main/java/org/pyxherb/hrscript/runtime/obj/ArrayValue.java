package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.type.Type;

import java.util.Vector;

public class ArrayValue extends Value {
	public Type elementType;
	public Vector<Value> elements;

	public ArrayValue() {
		super(Kind.Array);
	}
}
