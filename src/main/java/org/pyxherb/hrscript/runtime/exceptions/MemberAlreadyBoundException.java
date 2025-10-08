package org.pyxherb.hrscript.runtime.exceptions;

import org.pyxherb.hrscript.runtime.obj.MemberValue;

public class MemberAlreadyBoundException extends RuntimeException {
	MemberValue member;

	public MemberAlreadyBoundException(MemberValue member) {
		super("Member '" + member.getName() + "' is already bound to a module");
		this.member = member;
	}
}
