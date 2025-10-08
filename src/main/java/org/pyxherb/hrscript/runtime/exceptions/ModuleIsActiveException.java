package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.interpreter.Module;

public class ModuleIsActiveException extends RuntimeException {
	Module mod;

	public ModuleIsActiveException(Module mod) {
		super("Module '" + mod.getName() + "' is already bound to a interpreter");
		this.mod = mod;
	}
}
