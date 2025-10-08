package org.pyxherb.hrscript.runtime.interpreter;

public class Opcodes {
	public static final byte
		INVALID = 0,

	LOAD = INVALID + 1,
		RLOAD = LOAD + 1,
		STORE = RLOAD + 1,

	MOV = STORE + 1,

	LARG = MOV + 1,
		LVAR = LARG + 1,

	LVALUE = LVAR + 1,

	ENTER = LVALUE + 1,
		LEAVE = ENTER + 1,

	ADD = LEAVE + 1,
		SUB = ADD + 1,
		MUL = SUB + 1,
		DIV = MUL + 1,
		MOD = DIV + 1,
		AND = MOD + 1,
		OR = AND + 1,
		XOR = OR + 1,
		EQ = XOR + 1,
		NEQ = EQ + 1,
		LT = NEQ + 1,
		GT = LT + 1,
		LTEQ = GT + 1,
		GTEQ = LTEQ + 1,
		LSH = GTEQ + 1,
		RSH = LSH + 1,
		CMP = RSH + 1,

	NOT = CMP + 1,
		LNOT = NOT + 1,
		NEG = LNOT + 1,

	AT = NEG + 1,

	JMP = AT + 1,
		JT = JMP + 1,
		JF = JT + 1,

	PUSHARG = JF + 1,

	CALL = PUSHARG + 1,
		RET = CALL + 1,

	COYIELD = RET + 1,
	CORESUME = COYIELD + 1,
	CODONE = CORESUME + 1,

	NEW = CODONE + 1,
		ARRNEW = NEW + 1,

	CAST = ARRNEW + 1,
		PHI = CAST + 1;
}
