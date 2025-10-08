package org.pyxherb.hrscript.runtime.obj;

import org.pyxherb.hrscript.runtime.type.Type;

import java.util.HashMap;

public class StructValue extends TypeDefValue {
	public StructValue(Kind kind) {
		super(Kind.Struct);
	}

	public static class Member {
		Type type;
	}

	public HashMap<String, Member> members;
}
