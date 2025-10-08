package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.exceptions.MemberAlreadyBoundException;
import org.pyxherb.hrscript.runtime.interpreter.Module;

public class MemberValue extends Value {
	private String name;
	private Module boundModule;

	public MemberValue(Kind kind) {
		super(kind);
	}

	public void bindTo(Module mod) {
		mod.members.put(name, this);
		boundModule = mod;
	}

	public void unbind() {
		boundModule.members.remove(name);
		boundModule = null;
	}

	public void setName(String name) {
		if(boundModule != null) {
			throw new MemberAlreadyBoundException(this);
		}
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public Module getBoundModule() {
		return boundModule;
	}
}
