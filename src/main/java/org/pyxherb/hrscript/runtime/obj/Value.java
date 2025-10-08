package org.pyxherb.hrscript.runtime.obj;

public class Value {
	public enum Kind {
		Int,
		Long,
		Float,
		Double,
		String,
		Boolean,
		Array,
		Fn,
		Struct,
		Var,
		Coroutine,
		IdRef,
	}

	public final Kind kind;

	public Value(Kind kind) {
		this.kind = kind;
	}
}
