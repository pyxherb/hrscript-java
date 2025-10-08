package org.pyxherb.hrscript.runtime.interpreter;

import org.pyxherb.hrscript.runtime.obj.Value;

public class Instruction {
	public static final int INVALID_REG = 0x7fffffff;
	public int outputReg = INVALID_REG;
	public byte opcode;
	public Value[] operands;
}
