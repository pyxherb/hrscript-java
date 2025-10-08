package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.obj.FnValue;

public class RequiresOutputRegException extends FnExecException {
	public RequiresOutputRegException(FnValue fn, int offset) {
		super(fn, offset);
	}
}
