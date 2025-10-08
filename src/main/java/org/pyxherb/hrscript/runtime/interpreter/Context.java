package org.pyxherb.hrscript.runtime.interpreter;

import org.pyxherb.hrscript.runtime.obj.FnValue;
import org.pyxherb.hrscript.runtime.obj.Value;
import org.pyxherb.hrscript.runtime.obj.VarValue;

import java.util.Vector;

public class Context {
	public FnValue currentFn;
	public int currentIns;
	public Vector<VarValue> localVars;
	public Vector<Value> registers;
}
