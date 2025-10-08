package org.pyxherb.hrscript.runtime.interpreter;

import org.pyxherb.hrscript.runtime.exceptions.MemberAlreadyBoundException;
import org.pyxherb.hrscript.runtime.exceptions.ModuleIsActiveException;
import org.pyxherb.hrscript.runtime.obj.FnValue;
import org.pyxherb.hrscript.runtime.obj.MemberValue;
import org.pyxherb.hrscript.runtime.obj.VarValue;

import java.util.HashMap;

public class Module {
	private String name;
	public HashMap<String, MemberValue> members;
	private Interpreter interpreter;

	public void bindTo(Interpreter interpreter) {
		interpreter.activeModules.put(name, this);
		this.interpreter = interpreter;
	}

	public void unbind() {
		interpreter.activeModules.remove(name);
		interpreter = null;
	}

	public void setName(String name) {
		if(interpreter != null) {
			throw new ModuleIsActiveException(this);
		}
		this.name = name;
	}

	public String getName() {
		return name;
	}
}
