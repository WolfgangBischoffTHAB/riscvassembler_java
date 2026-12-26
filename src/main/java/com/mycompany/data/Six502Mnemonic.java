package com.mycompany.data;

import org.antlr.v4.runtime.atn.SemanticContext.AND;
import org.antlr.v4.runtime.atn.SemanticContext.OR;

import com.ibm.icu.impl.locale.XLikelySubtags.LSR;
import com.mycompany.common.ByteArrayUtil;
import com.mycompany.memory.Memory;

/**
 * https://www.masswerk.at/6502/6502_instruction_set.html
 *
 * @param accumulator
 * @return
 */
public enum Six502Mnemonic {

    // @formatter:off

    // ADC add with carry
    // Add Memory to Accumulator with Carry

    // A + M + C -> A, C
    // N	Z	C	I	D	V
    // +	+	+	-	-	+
    // addressing	assembler	    opc	bytes	cycles
    // immediate	ADC #oper	    69	2	    2
    // zeropage	    ADC oper	    65	2	    3
    // zeropage,X	ADC oper,X	    75	2	    4
    // absolute	    ADC oper	    6D	3	    4
    // absolute,X	ADC oper,X	    7D	3	    4*
    // absolute,Y	ADC oper,Y	    79	3	    4*
    // (indirect,X)	ADC (oper,X)	61	2	    6
    // (indirect),Y	ADC (oper),Y	71	2	    5*

    I_ADC_IMMEDIATE(false, 0x69),
    I_ADC_ZEROPAGE(false, 0x65),
    I_ADC_ZEROPAGE_X(false, 0x75),
    I_ADC_ABSOLUTE(false, 0x6D),
    I_ADC_ABSOLUTE_X(false, 0x7D),
    I_ADC_ABSOLUTE_Y(false, 0x79),
    I_ADC_INDIRECT_X(false, 0x61),
    I_ADC_INDIRECT_Y(false, 0x71),


    // AND
    // AND Memory with Accumulator

    // A AND M -> A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	    opc	bytes	cycles
    // immediate	AND #oper	    29	2	    2
    // zeropage	    AND oper	    25	2	    3
    // zeropage,X	AND oper,X	    35	2	    4
    // absolute	    AND oper	    2D	3	    4
    // absolute,X	AND oper,X	    3D	3	    4*
    // absolute,Y	AND oper,Y	    39	3	    4*
    // (indirect,X)	AND (oper,X)	21	2	    6
    // (indirect),Y	AND (oper),Y	31	2	    5*

    I_AND_IMMEDIATE(false, 0x29),
    I_AND_ZEROPAGE(false, 0x25),
    I_AND_ZEROPAGE_X(false, 0x35),
    I_AND_ABSOLUTE(false, 0x2D),
    I_AND_ABSOLUTE_X(false, 0x3D),
    I_AND_ABSOLUTE_Y(false, 0x39),
    I_AND_INDIRECT_X(false, 0x21),
    I_AND_INDIRECT_Y(false, 0x31),

    // ASL
    // Shift Left One Bit (Memory or Accumulator)

    // C <- [76543210] <- 0
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // accumulator	ASL A	    0A	1	    2
    // zeropage	    ASL oper	06	2	    5
    // zeropage,X	ASL oper,X	16	2	    6
    // absolute	    ASL oper	0E	3	    6
    // absolute,X	ASL oper,X	1E	3	    7

    I_ASL_ACCUMULATOR(false, 0x0A),
    //I_ASL_IMMEDIATE(false, 0x29),
    I_ASL_ZEROPAGE(false, 0x06),
    I_ASL_ZEROPAGE_X(false, 0x16),
    I_ASL_ABSOLUTE(false, 0x0E),
    I_ASL_ABSOLUTE_X(false, 0x1E),
    // I_ASL_ABSOLUTE_Y(false, 0x39),
    // I_ASL_INDIRECT_X(false, 0x21),
    // I_ASL_INDIRECT_Y(false, 0x31),

    // BCC
    // Branch on Carry Clear

    // branch on C = 0
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BCC oper	90	2	    2**

    I_BCC_RELATIVE(false, 0x90),

    // BCS
    // Branch on Carry Set

    // branch on C = 1
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BCS oper	B0	2	    2**

    I_BCS_RELATIVE(false, 0xB0),

    // BEQ
    // Branch on Result Zero

    // branch on Z = 1
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BEQ oper	F0	2	    2**

    I_BEQ_RELATIVE(false, 0xF0),

    // BIT
    // Test Bits in Memory with Accumulator

    // bits 7 and 6 of operand are transfered to bit 7 and 6 of SR (N,V);
    // the zero-flag is set according to the result of the operand AND
    // the accumulator (set, if the result is zero, unset otherwise).
    // This allows a quick check of a few bits at once without affecting
    // any of the registers, other than the status register (SR).

    // → Further details.

    // A AND M -> Z, M7 -> N, M6 -> V
    // N	Z	C	I	D	V
    // M7	+	-	-	-	M6
    // addressing	assembler	opc	bytes	cycles
    // zeropage	    BIT oper	24	2	    3
    // absolute	    BIT oper	2C	3	    4

    I_BIT_ZEROPAGE(false, 0x24),
    I_BIT_ABSOLUTE(false, 0x2C),

    // BMI
    // Branch on Result Minus

    // branch on N = 1
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BMI oper	30	2	    2**

    I_BMI_RELATIVE(false, 0x30),

    // BNE
    // Branch on Result not Zero

    // branch on Z = 0
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BNE oper	D0	2	    2**

    I_BNE_RELATIVE(false, 0xD0),

    // BPL
    // Branch on Result Plus

    // branch on N = 0
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BPL oper	10	2	    2**

    I_BPL_RELATIVE(false, 0x10),

    // BRK
    // Force Break

    // BRK initiates a software interrupt similar to a hardware
    // interrupt (IRQ). The return address pushed to the stack is
    // PC+2, providing an extra byte of spacing for a break mark
    // (identifying a reason for the break.)
    // The status register will be pushed to the stack with the break
    // flag set to 1. However, when retrieved during RTI or by a PLP
    // instruction, the break flag will be ignored.
    // The interrupt disable flag is not set automatically.

    // → Further details.

    // interrupt,
    // push PC+2, push SR
    // N	Z	C	I	D	V
    // -	-	-	1	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    BRK	        00	1	    7

    I_BRK_IMPLIED(false, 0x00),

    // BVC
    // Branch on Overflow Clear

    // branch on V = 0
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BVC oper	50	2	    2**

    I_BVC_RELATIVE(false, 0x50),

    // BVS
    // Branch on Overflow Set

    // branch on V = 1
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // relative	    BVS oper	70	2	    2**

    I_BVS_RELATIVE(false, 0x70),

    // CLC
    // Clear Carry Flag

    // 0 -> C
    // N	Z	C	I	D	V
    // -	-	0	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    CLC	        18	1	    2

    I_CLC_IMPLIED(false, 0x18),

    // CLD
    // Clear Decimal Mode

    // 0 -> D
    // N	Z	C	I	D	V
    // -	-	-	-	0	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    CLD	        D8	1	    2

    /** 0xD8 clear decimal */
    I_CLD(false, 0xD8),
    I_CLD_IMPLIED(false, 0xD8),

    // CLI
    // Clear Interrupt Disable Bit

    // 0 -> I
    // N	Z	C	I	D	V
    // -	-	-	0	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    CLI	        8	1	    2

    I_CLI_IMPLIED(false, 0x08),

    // CLV
    // Clear Overflow Flag

    // 0 -> V
    // N	Z	C	I	D	V
    // -	-	-	-	-	0
    // addressing	assembler	opc	bytes	cycles
    // implied	    CLV	        B8	1	    2

    I_CLV_IMPLIED(false, 0xB8),

    // CMP
    // Compare Memory with Accumulator

    // A - M
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	    opc	bytes	cycles
    // immediate	CMP #oper	    C9	2	    2
    // zeropage	    CMP oper	    C5	2	    3
    // zeropage,X	CMP oper,X	    D5	2	    4
    // absolute	    CMP oper	    CD	3	    4
    // absolute,X	CMP oper,X	    DD	3	    4*
    // absolute,Y	CMP oper,Y	    D9	3	    4*
    // (indirect,X)	CMP (oper,X)	C1	2	    6
    // (indirect),Y	CMP (oper),Y	D1	2	    5*

    I_CMP_IMMEDIATE(false, 0xC9),
    I_CMP_ZEROPAGE(false, 0xC5),
    I_CMP_ZEROPAGE_X(false, 0xD5),
    I_CMP_ABSOLUTE(false, 0xCD),
    I_CMP_ABSOLUTE_X(false, 0xDD),
    I_CMP_ABSOLUTE_Y(false, 0xD9),
    I_CMP_INDIRECT_X(false, 0xC1),
    I_CMP_INDIRECT_Y(false, 0xD1),

    // CPX
    // Compare Memory and Index X

    // X - M
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // immediate	CPX #oper	E0	2	    2
    // zeropage	    CPX oper	E4	2	    3
    // absolute	    CPX oper	EC	3	    4

    I_CPX_IMMEDIATE(false, 0xE0),
    I_CPX_ZEROPAGE(false, 0xE4),
    I_CPX_ABSOLUTE(false, 0xEC),

    // CPY
    // Compare Memory and Index Y

    // Y - M
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // immediate	CPY #oper	C0	2	    2
    // zeropage	    CPY oper	C4	2	    3
    // absolute	    CPY oper	CC	3	    4

    I_CPY_IMMEDIATE(false, 0xC0),
    I_CPY_ZEROPAGE(false, 0xC4),
    I_CPY_ABSOLUTE(false, 0xCC),

    // DEC
    // Decrement Memory by One

    // M - 1 -> M
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // zeropage	    DEC oper	C6	2	    5
    // zeropage,X	DEC oper,X	D6	2	    6
    // absolute	    DEC oper	CE	3	    6
    // absolute,X	DEC oper,X	DE	3	    7

    // I_CMP_IMMEDIATE(false, 0xC9),
    I_DEC_ZEROPAGE(false, 0xC6),
    I_DEC_ZEROPAGE_X(false, 0xD6),
    I_DEC_ABSOLUTE(false, 0xCE),
    I_DEC_ABSOLUTE_X(false, 0xDE),
    // I_CMP_ABSOLUTE_Y(false, 0xD9),
    // I_CMP_INDIRECT_X(false, 0xC1),
    // I_CMP_INDIRECT_Y(false, 0xD1),

    // DEX
    // Decrement Index X by One

    // X - 1 -> X
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    DEX	        CA	1	    2

    I_DEX_IMPLIED(false, 0xCA),

    // DEY
    // Decrement Index Y by One

    // Y - 1 -> Y
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    DEY	        88	1	    2

    I_DEY_IMPLIED(false, 0x88),

    // EOR
    // Exclusive-OR Memory with Accumulator

    // A EOR M -> A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	    opc	bytes	cycles
    // immediate	EOR #oper	    49	2	    2
    // zeropage	    EOR oper	    45	2	    3
    // zeropage,X	EOR oper,X	    55	2	    4
    // absolute	    EOR oper	    4D	3	    4
    // absolute,X	EOR oper,X	    5D	3	    4*
    // absolute,Y	EOR oper,Y	    59	3	    4*
    // (indirect,X)	EOR (oper,X)	41	2	    6
    // (indirect),Y	EOR (oper),Y	51	2	    5*

    I_EOR_IMMEDIATE(false, 0x49),
    I_EOR_ZEROPAGE(false, 0x45),
    I_EOR_ZEROPAGE_X(false, 0x55),
    I_EOR_ABSOLUTE(false, 0x4D),
    I_EOR_ABSOLUTE_X(false, 0x5D),
    I_EOR_ABSOLUTE_Y(false, 0x59),
    I_EOR_INDIRECT_X(false, 0x41),
    I_EOR_INDIRECT_Y(false, 0x51),

    // INC
    // Increment Memory by One

    // M + 1 -> M
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // zeropage	    INC oper	E6	2	    5
    // zeropage,X	INC oper,X	F6	2	    6
    // absolute	    INC oper	EE	3	    6
    // absolute,X	INC oper,X	FE	3	    7

    I_INC_ZEROPAGE(false, 0xE6),
    I_INC_ZEROPAGE_X(false, 0xF6),
    I_INC_ABSOLUTE(false, 0xEE),
    I_INC_ABSOLUTE_X(false, 0xFE),

    // INX
    // Increment Index X by One

    // X + 1 -> X
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    INX	        E8	1	    2

    I_INX_IMPLIED(false, 0xE8),

    // INY
    // Increment Index Y by One

    // Y + 1 -> Y
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    INY	        C8	1	    2

    I_INY_IMPLIED(false, 0xC8),

    // JMP
    // Jump to New Location

    // operand 1st byte -> PCL
    // operand 2nd byte -> PCH
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // absolute	    JMP oper	4C	3	    3
    // indirect	    JMP (oper)	6C	3	    5***

    I_JMP_ABSOLUTE(false, 0x4C),
    I_JMP_INDIRECT(false, 0x6C),

    // JSR
    // Jump to New Location Saving Return Address

    // push (PC+2),
    // operand 1st byte -> PCL
    // operand 2nd byte -> PCH
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // absolute	    JSR oper	20	3	    6

    I_JSR_ABSOLUTE(false, 0x20),

    // LDA - load accumulator - https://www.masswerk.at/6502/6502_instruction_set.html#LDA

    // addressing	assembler	    opc	bytes	cycles
    // immediate	LDA #oper	    A9	2	2
    // zeropage	    LDA oper	    A5	2	3
    // zeropage,X	LDA oper,X	    B5	2	4
    // absolute	    LDA oper	    AD	3	4
    // absolute,X	LDA oper,X	    BD	3	4*
    // absolute,Y	LDA oper,Y	    B9	3	4*
    // (indirect,X)	LDA (oper,X)	A1	2	6
    // (indirect),Y	LDA (oper),Y	B1	2	5*

    /** 0xA9 #immediate */
    I_LDA(false, 0xA9),
    I_LDA_IMMEDIATE(false, 0xA9),
    I_LDA_ZEROPAGE(false, 0xA5),
    I_LDA_ZEROPAGE_X(false, 0xB5),
    I_LDA_ABSOLUTE(false, 0xAD),
    I_LDA_ABSOLUTE_X(false, 0xBD),
    I_LDA_ABSOLUTE_Y(false, 0xB9),
    I_LDA_INDIRECT_X(false, 0xA1),
    I_LDA_INDIRECT_Y(false, 0xB1),

    // LDX
    // Load Index X with Memory

    // M -> X
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // immediate	LDX #oper	A2	2	    2
    // zeropage	    LDX oper	A6	2	    3
    // zeropage,Y	LDX oper,Y	B6	2	    4
    // absolute	    LDX oper	AE	3	    4
    // absolute,Y	LDX oper,Y	BE	3	    4*

    I_LDX_ACCUMULATOR(false, 0xA2),
    I_LDX_ZEROPAGE(false, 0xA6),
    I_LDX_ZEROPAGE_X(false, 0xB6),
    I_LDX_ABSOLUTE(false, 0xAE),
    I_LDX_ABSOLUTE_X(false, 0xBE),

    // LDY
    // Load Index Y with Memory

    // M -> Y
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // immediate	LDY #oper	A0	2	    2
    // zeropage	    LDY oper	A4	2	    3
    // zeropage,X	LDY oper,X	B4	2	    4
    // absolute	    DY oper	    AC	3	    4
    // absolute,X	LDY oper,X	BC	3	    4*

    I_LDY_ACCUMULATOR(false, 0xA0),
    I_LDY_ZEROPAGE(false, 0xA4),
    I_LDY_ZEROPAGE_X(false, 0xB4),
    I_LDY_ABSOLUTE(false, 0xAC),
    I_LDY_ABSOLUTE_X(false, 0xBC),

    // LSR
    // Shift One Bit Right (Memory or Accumulator)

    // 0 -> [76543210] -> C
    // N	Z	C	I	D	V
    // 0	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // accumulator	LSR A	    4A	1	    2
    // zeropage	    LSR oper	46	2	    5
    // zeropage,X	LSR oper,X	56	2	    6
    // absolute	    LSR oper	4E	3	    6
    // absolute,X	LSR oper,X	5E	3	    7

    I_LSR_ACCUMULATOR(false, 0x4A),
    I_LSR_ZEROPAGE(false, 0x46),
    I_LSR_ZEROPAGE_X(false, 0x56),
    I_LSR_ABSOLUTE(false, 0x4E),
    I_LSR_ABSOLUTE_X(false, 0x5E),

    // NOP
    // No Operation

    // ---
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    NOP	        EA	1	    2

    I_NOP_IMPLIED(false, 0xEA),

    // ORA
    // OR Memory with Accumulator

    // A OR M -> A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	    opc	bytes	cycles
    // immediate	ORA #oper	    09	2	    2
    // zeropage	    ORA oper	    05	2	    3
    // zeropage,X	ORA oper,X	    15	2	    4
    // absolute	    ORA oper	    0D	3	    4
    // absolute,X	ORA oper,X	    1D	3	    4*
    // absolute,Y	ORA oper,Y	    19	3	    4*
    // (indirect,X)	ORA (oper,X)	01	2	    6
    // (indirect),Y	ORA (oper),Y	11	2	    5*

    I_ORA_IMMEDIATE(false, 0x09),
    I_ORA_ZEROPAGE(false, 0x05),
    I_ORA_ZEROPAGE_X(false, 0x15),
    I_ORA_ABSOLUTE(false, 0x0D),
    I_ORA_ABSOLUTE_X(false, 0x1D),
    I_ORA_ABSOLUTE_Y(false, 0x19),
    I_ORA_INDIRECT_X(false, 0x01),
    I_ORA_INDIRECT_Y(false, 0x11),

    // PHA
    // Push Accumulator on Stack

    // push A
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    PHA	        48	1	    3

    I_PHA_IMPLIED(false, 0x48),

    // PHP
    // Push Processor Status on Stack

    // The status register will be pushed with the break
    // flag and bit 5 set to 1.

    // push SR
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    PHP	        08	1	    3

    I_PHP_IMPLIED(false, 0x08),

    // PLA
    // Pull Accumulator from Stack

    // pull A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    PLA	        68	1	    4

    I_PLA_IMPLIED(false, 0x68),

    // PLP
    // Pull Processor Status from Stack

    // The status register will be pulled with the break
    // flag and bit 5 ignored.

    // pull SR
    // N	Z	C	I	D	V
    // from stack
    // addressing	assembler	opc	bytes	cycles
    // implied	    PLP	        28	1	    4

    I_PLP_IMPLIED(false, 0x28),

    // ROL
    // Rotate One Bit Left (Memory or Accumulator)

    // C <- [76543210] <- C
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // accumulator	ROL A	    2A	1	    2
    // zeropage	    ROL oper	26	2	    5
    // zeropage,X	ROL oper,X	36	2	    6
    // absolute	    ROL oper	2E	3	    6
    // absolute,X	ROL oper,X	3E	3	    7

    I_ROL_ACCUMULATOR(false, 0x2A),
    I_ROL_ZEROPAGE(false, 0x26),
    I_ROL_ZEROPAGE_X(false, 0x36),
    I_ROL_ABSOLUTE(false, 0x2E),
    I_ROL_ABSOLUTE_X(false, 0x3E),

    // ROR
    // Rotate One Bit Right (Memory or Accumulator)

    // C -> [76543210] -> C
    // N	Z	C	I	D	V
    // +	+	+	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // accumulator	ROR A	    6A	1	    2
    // zeropage	    ROR oper	66	2	    5
    // zeropage,X	ROR oper,X	76	2	    6
    // absolute	    ROR oper	6E	3	    6
    // absolute,X	ROR oper,X	7E	3	    7

    I_ROR_ACCUMULATOR(false, 0x6A),
    I_ROR_ZEROPAGE(false, 0x66),
    I_ROR_ZEROPAGE_X(false, 0x76),
    I_ROR_ABSOLUTE(false, 0x6E),
    I_ROR_ABSOLUTE_X(false, 0x7E),

    // RTI
    // Return from Interrupt

    // The status register is pulled with the break flag
    // and bit 5 ignored. Then PC is pulled from the stack.

    // pull SR, pull PC
    // N	Z	C	I	D	V
    // from stack
    // addressing	assembler	opc	bytes	cycles
    // implied	    RTI	        40	1	    6

    I_RTI_IMPLIED(false, 0x40),

    // RTS
    // Return from Subroutine

    // pull PC, PC+1 -> PC
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    RTS	        60	1	    6

    I_RTS_IMPLIED(false, 0x60),

    // SBC
    // Subtract Memory from Accumulator with Borrow

    // A - M - C̅ -> A
    // N	Z	C	I	D	V
    // +	+	+	-	-	+
    // addressing	assembler	    opc	bytes	cycles
    // immediate	SBC #oper	    E9	2	    2
    // zeropage	    SBC oper	    E5	2	    3
    // zeropage,X	SBC oper,X	    F5	2	    4
    // absolute	    SBC oper	    ED	3	    4
    // absolute,X	SBC oper,X	    FD	3	    4*
    // absolute,Y	SBC oper,Y	    F9	3	    4*
    // (indirect,X)	SBC (oper,X)	E1	2	    6
    // (indirect),Y	SBC (oper),Y	F1	2	    5*

    I_SBC_IMMEDIATE(false, 0xE9),
    I_SBC_ZEROPAGE(false, 0xE5),
    I_SBC_ZEROPAGE_X(false, 0xF5),
    I_SBC_ABSOLUTE(false, 0xED),
    I_SBC_ABSOLUTE_X(false, 0xFD),
    I_SBC_ABSOLUTE_Y(false, 0xF9),
    I_SBC_INDIRECT_X(false, 0xE1),
    I_SBC_INDIRECT_Y(false, 0xF1),

    // SEC
    // Set Carry Flag

    // 1 -> C
    // N	Z	C	I	D	V
    // -	-	1	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    SEC	        38	1	    2

     I_SEC_IMPLIED(false, 0x38),

    // SED
    // Set Decimal Flag

    // 1 -> D
    // N	Z	C	I	D	V
    // -	-	-	-	1	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    SED	        F8	1	    2

    I_SED_IMPLIED(false, 0xF8),

    // SEI
    // Set Interrupt Disable Status

    // 1 -> I
    // N	Z	C	I	D	V
    // -	-	-	1	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    SEI	        78	1	    2

    I_SEI_IMPLIED(false, 0x78),

    // STA
    // Store Accumulator in Memory

    // A -> M
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	    opc	bytes	cycles
    // zeropage	    STA oper	    85	2	    3
    // zeropage,X	STA oper,X	    95	2	    4
    // absolute	    STA oper	    8D	3	    4
    // absolute,X	STA oper,X	    9D	3	    5
    // absolute,Y	STA oper,Y	    99	3	    5
    // (indirect,X)	STA (oper,X)	81	2	    6
    // (indirect),Y	STA (oper),Y	91	2	    6

    // I_STA_IMMEDIATE(false, 0xE9),
    I_STA_ZEROPAGE(false, 0x85),
    I_STA_ZEROPAGE_X(false, 0x95),
    I_STA_ABSOLUTE(false, 0x8D),
    I_STA_ABSOLUTE_X(false, 0x9D),
    I_STA_ABSOLUTE_Y(false, 0x99),
    I_STA_INDIRECT_X(false, 0x81),
    I_STA_INDIRECT_Y(false, 0x91),

    // STX
    // Store Index X in Memory

    // X -> M
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // zeropage	    STX oper	86	2	    3
    // zeropage,Y	STX oper,Y	96	2	    4
    // absolute	    STX oper	8E	3	    4

    I_STX_ZEROPAGE(false, 0x86),
    I_STX_ZEROPAGE_X(false, 0x96),
    I_STX_ABSOLUTE(false, 0x8E),

    // STY
    // Sore Index Y in Memory

    // Y -> M
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // zeropage	    STY oper	84	2	    3
    // zeropage,X	STY oper,X	94	2	    4
    // absolute	    STY oper	8C	3	    4

    I_STY_ZEROPAGE(false, 0x84),
    I_STY_ZEROPAGE_X(false, 0x94),
    I_STY_ABSOLUTE(false, 0x8C),

    // TAX
    // Transfer Accumulator to Index X

    // A -> X
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TAX	        AA	1	    2

    I_TAX_IMPLIED(false, 0xAA),

    // TAY
    // Transfer Accumulator to Index Y

    // A -> Y
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TAY	        A8	1	    2

    I_TAY_IMPLIED(false, 0xA8),

    // TSX
    // Transfer Stack Pointer to Index X

    // SP -> X
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TSX	        BA	1	    2

    I_TSX_IMPLIED(false, 0xBA),

    // TXA
    // Transfer Index X to Accumulator

    // X -> A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TXA	        8A	1	    2

    I_TXA_IMPLIED(false, 0x8A),

    // TXS
    // Transfer Index X to Stack Register

    // X -> SP
    // N	Z	C	I	D	V
    // -	-	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TXS	        9A	1	    2

    I_TXS_IMPLIED(false, 0x9A),

    // TYA
    // Transfer Index Y to Accumulator

    // Y -> A
    // N	Z	C	I	D	V
    // +	+	-	-	-	-
    // addressing	assembler	opc	bytes	cycles
    // implied	    TYA	        98	1	    2

    I_TYA_IMPLIED(false, 0x98),

    // @formatter:on




    I_UNKNOWN(true, 0x00);

    private boolean pseudo;
    private int opcode;

    Six502Mnemonic(final boolean pseudo, final int opcode) {
        this.pseudo = pseudo;
        this.opcode = opcode;
    }

    public boolean isPseudo() {
        return pseudo;
    }

    public int getOpcode() {
        return opcode;
    }

    public static Six502Mnemonic fromString(final String mnemonic) {

        if (mnemonic.equalsIgnoreCase("CLD")) {
            return I_CLD;
        } else if (mnemonic.equalsIgnoreCase("LDA")) {
            return I_LDA;
        }

        throw new RuntimeException("Unknown instruction: \"" + mnemonic + "\"");
    }

    public static String toString(final Six502Mnemonic mnemonic) {

        switch (mnemonic) {

            case I_CLD:
                return "cld";

            case I_LDA:
                return "lda";

            default:
                throw new RuntimeException("Unknown 6502 mnemonic: \"" + mnemonic + "\"");
        }
    }

    public static Six502Mnemonic fromByte(final int opcode) {

        switch (opcode) {

            case 0xD8:
                return Six502Mnemonic.I_CLD;

            case 0xA9:
                return Six502Mnemonic.I_LDA_IMMEDIATE;

            case 0xE8

            default:
                throw new RuntimeException("Unknown 6502 mnemonic " + ByteArrayUtil.byteToHex(opcode));

        }
    }

    public static int toOpCode(final Six502Mnemonic mnemonic) {
        return mnemonic.getOpcode();
    }

}
