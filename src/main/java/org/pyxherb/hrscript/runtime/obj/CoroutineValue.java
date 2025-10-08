package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.interpreter.Context;

public class CoroutineValue extends Value {
	public Context context;

	public CoroutineValue() {
		super(Kind.Coroutine);
	}
}
