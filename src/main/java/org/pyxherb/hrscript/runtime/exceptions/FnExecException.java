package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.obj.FnValue;

public class FnExecException extends RuntimeException {
	FnValue fn;
	int offset;

	public FnExecException(FnValue fn, int offset) {
		super(fn.getBoundModule() == null
			? "Function '" + fn.getName() + "' at offset " + offset
			: "Function '" + fn.getName() + "' in module '" + fn.getBoundModule().getName() + "' at offset " + offset);
		this.fn = fn;
		this.offset = offset;
	}
}
