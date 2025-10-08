package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.obj.FnValue;

public class InvalidOperandNumberException extends FnExecException {
	public InvalidOperandNumberException(FnValue fn, int offset) {
		super(fn, offset);
	}
}
