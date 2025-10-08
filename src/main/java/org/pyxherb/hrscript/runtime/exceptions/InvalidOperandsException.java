package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.obj.FnValue;

public class InvalidOperandsException extends FnExecException {
	public int index;

	public InvalidOperandsException(FnValue fn, int offset, int index) {
		super(fn, offset);
		this.index = index;
	}
}
