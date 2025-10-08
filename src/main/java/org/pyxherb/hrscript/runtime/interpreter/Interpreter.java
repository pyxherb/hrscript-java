package org.pyxherb.hrscript.runtime.interpreter;

import org.pyxherb.hrscript.runtime.exceptions.InvalidOperandNumberException;
import org.pyxherb.hrscript.runtime.exceptions.InvalidOperandsException;
import org.pyxherb.hrscript.runtime.exceptions.RequiresOutputRegException;
import org.pyxherb.hrscript.runtime.obj.Value;

import java.util.HashMap;

import static org.pyxherb.hrscript.runtime.interpreter.Instruction.INVALID_REG;
import static org.pyxherb.hrscript.runtime.interpreter.Opcodes.*;

public class Interpreter {
	HashMap<String, Module> activeModules;

	public static int expectOutputReg(Context context, Instruction instruction) {
		if(instruction.outputReg == INVALID_REG)
			throw new RequiresOutputRegException(context.currentFn, context.currentIns);
		return instruction.outputReg;
	}

	public static void verifyOperandNumber(Context context, Instruction instruction, int expectedNumber) {
		if(instruction.operands.length != expectedNumber)
			throw new InvalidOperandNumberException(context.currentFn, context.currentIns);
	}

	public static void verifyOperandKind(Context context, Value value, Value.Kind expectedKind, int index) {
		if(value.kind != expectedKind)
			throw new InvalidOperandsException(context.currentFn, context.currentIns, index);
	}

	public Value execIns(Context context, Module module) {
		Instruction instruction = context.currentFn.body[context.currentIns];

		switch(instruction.opcode) {
			case LOAD:
				verifyOperandNumber(context, instruction, 2);
				verifyOperandKind(context, instruction.operands[0], Value.Kind.IdRef, 0);
				break;
		}

		return null;
	}
}
