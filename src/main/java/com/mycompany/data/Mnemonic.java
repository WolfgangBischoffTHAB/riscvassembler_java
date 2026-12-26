package com.mycompany.data;

/**
 * 32-bit Instructions. See doc\riscv-spec-v2.2.pdf.
 */
public enum Mnemonic {

    //
    // Custom
    //

    I_BRK(false), // custom breakpoint instruction
    I_PRINT_REG(false), // print register debug instruction

    //
    // RV32 I
    //

    I_ADD(false),
    I_ADDI(false),
    I_AND(false),
    I_ANDI(false),
    I_AUIPC(false),

    // custom test
    I_ADD1(false),

    I_BEQ(false),
    I_BEQZ(true),
    I_BGE(false),
    I_BGEU(false),
    I_BGEZ(true),
    I_BGT(true),
    I_BGTU(true),
    I_BGTZ(true),
    I_BLT(false),
    I_BLTU(false),
    I_BLTZ(true),
    I_BLE(true),
    I_BLEU(true),
    I_BLEZ(true),
    I_BNE(false),
    I_BNEU(false),
    I_BNEZ(true),

    I_CALL(true),

    I_ECALL(false),
    I_EBREAK(false),

    I_FENCE(false),

    I_J(true),
    I_JR(true), // JR - Jump Register - jalr x0, rs, 0 (see RISC-V Assembly Programmer's Manual)
    I_JALR(false),
    I_JAL(false), // rd <- pc + 4; pc <- pc + imm20

    I_LA(true),
    I_LW(false),
    I_LH(false),
    I_LHU(false),
    I_LB(false),
    I_LBU(false),
    I_LBW(false),
    I_LI(true),
    I_LUI(false),

    I_MV(true),
    I_MRET(false), // privileged, return from a trap (exception or interrupt)

    I_NOP(true),
    I_NOT(false),

    I_OR(false),
    I_ORI(false),

    I_RET(true), // Return from subroutine Implementation: JALR zero, 0(ra)

    // shift instructions
    I_SLL(false),
    I_SLLI(false),
    I_SRL(false),
    I_SRLI(false),
    I_SRA(false),
    I_SRAI(false),

    // set instructions - https://projectf.io/posts/riscv-cheat-sheet/
    I_SLT(false),
    // SLTI (set less than immediate) places the value 1
    // in register rd if register rs1 is less than the sign-extended
    // immediate when both are treated as signed numbers, else 0 is written to rd.
    I_SLTI(false),
    I_SLTU(false),
    // Similar to SLTI but for unsigned (i.e., the immediate is first
    // sign-extended to XLEN bits then treated as an unsigned number).
    I_SLTIU(false),
    // implemented using: SLTIU rd, rs1, 1
    // The only unsigned number that is less than 1 is zero, so this sets
    // a 1 into rd only if rs1 is zero
    I_SEQZ(true),
    // implemented using SLTU rd, x0, rs2
    // the zero in the zero register (x0) is less than every number (sets 1 into rd)
    // other than zero itself (sets a 0 into rd in that case). This means
    // SLTU rd, x0, rs2 == SNEZ rd, rs2 sets a 1 if rs2 is not zero
    I_SNEZ(true),
    I_SLTZ(true), // SLT rd, rs, x0
    I_SGTZ(true), // SLT rd, x0, rs1

    // subtract
    I_SUB(false),

    // store instructions
    I_SW(false),
    I_SH(false),
    I_SB(false),

    I_WFI(false),

    I_XOR(false),
    I_XORI(false),

    //
    // RV64 UI 64 bits!!!
    //

    I_ADDIW(false),
    I_ADDW(false),

    I_LD(false),

    I_SD(false),

    //
    // Zifencei Extension for Instruction-Fetch Fence, Version 2.0
    //

    I_FENCEI(false),

    //
    // RV32C, C Expression
    //

    I_C_ADDI16SP(false), // add to stack pointer (non destructive)
    I_C_SWSP(false), // store word to stack

    //
    // Zicsr Extension (Command and Status Register)
    //

    I_CSRR(true),
    I_CSRRS(false),
    I_CSRWI(true),
    I_CSRRWI(false),
    I_CSRW(true),
    I_CSRRW(false),
    I_CSRS(true),
    I_CSRSI(true),
    I_CSRRSI(false),
    I_CSRC(true),
    I_CSRRC(false),
    I_CSRCI(true),
    I_CSRRCI(false),

    //
    // M Extension
    //

    I_MUL(false),
    I_MULH(false),
    I_MULHSU(false),
    I_MULHU(false),
    I_DIV(false),
    I_DIVU(false),
    I_REM(false),
    I_REMU(false),

    //
    // F-Extension (Floating Point)
    //

    I_FSW(false), // https://msyksphinz-self.github.io/riscv-isadoc/html/rvfd.html#fsw

    //
    // V-Extension (Vector Extension, RVV)
    //

    I_VSETVLI(false),
    I_VSETIVLI(false),
    I_VSETVL(false),
    I_VLE8_V(false),
    I_VLE16_V(false),
    I_VLE32_V(false),
    I_VLE64_V(false),
    I_VMSNE_VI(false),
    I_VADD_VV(false),
    I_VADD_VX(false),
    I_VADD_VI(false),
    I_VSE8_V(false),
    I_VSE16_V(false),
    I_VSE32_V(false),
    I_VSE64_V(false),
    I_VMV_V_I(false), // https://rvv-isadoc.readthedocs.io/en/latest/arith_permutation.html#vmerge-vmv
    I_VSLL_VV(false),
    I_VSLL_VX(false),
    I_VSLL_VI(false),
    I_VID(false),

    //
    // Matrix Extension ([R]ISC-[V] [M]atrix (= RVM) extension)
    //

    I_MSETIMLI(false),
    I_MLE32_M(false),
    I_MSE32_M(false),

    // //
    // // Special instructions to add extended functionality to the emulator
    // //

    // I_PUTS(true),

    //
    // NEORV32
    //

    // I-Type
    I_NEORV32_XTEA_KEY_WRITE(false),
    I_NEORV32_XTEA_KEY_READ(false),

    // R-Type
    I_NEORV32_XTEA_ENC_V0_C(false),
    I_NEORV32_XTEA_ENC_V1_C(false),
    I_NEORV32_XTEA_DEC_V0_C(false),
    I_NEORV32_XTEA_DEC_V1_C(false),
    I_NEORV32_XTEA_INIT_C(false),
    I_NEORV32_XTEA_ILLEGAL_INST_C(false),

    I_UNKNOWN(true);

    private boolean pseudo;

    Mnemonic(final boolean pseudo) {
        this.pseudo = pseudo;
    }

    public boolean isPseudo() {
        return pseudo;
    }

    public static Mnemonic fromString(final String mnemonic) {

        //
        // Custom
        //

        if (mnemonic.equalsIgnoreCase("BRK")) {
            return I_BRK; // custom instruction
        } else if (mnemonic.equalsIgnoreCase("PRINT_REG")) {
            return I_PRINT_REG; // custom instruction
        }

        //
        // RV32I
        //

        else if (mnemonic.equalsIgnoreCase("ADD")) {
            return I_ADD;
        } else if (mnemonic.equalsIgnoreCase("ADD1")) {
            return I_ADD1;
        } else if (mnemonic.equalsIgnoreCase("ADDI")) {
            return I_ADDI;
        } else if (mnemonic.equalsIgnoreCase("AND")) {
            return I_AND;
        } else if (mnemonic.equalsIgnoreCase("ANDI")) {
            return I_ANDI;
        } else if (mnemonic.equalsIgnoreCase("AUIPC")) {
            return I_AUIPC;
        } else if (mnemonic.equalsIgnoreCase("BEQ")) {
            return I_BEQ;
        } else if (mnemonic.equalsIgnoreCase("BEQZ")) {
            return I_BEQZ;
        } else if (mnemonic.equalsIgnoreCase("BGE")) {
            return I_BGE;
        } else if (mnemonic.equalsIgnoreCase("BGT")) {
            return I_BGT;
        } else if (mnemonic.equalsIgnoreCase("BGTU")) {
            return I_BGTU;
        } else if (mnemonic.equalsIgnoreCase("BLT")) {
            return I_BLT;
        } else if (mnemonic.equalsIgnoreCase("BLTU")) {
            return I_BLTU;
        } else if (mnemonic.equalsIgnoreCase("BLE")) {
            return I_BLE;
        } else if (mnemonic.equalsIgnoreCase("BLEU")) {
            return I_BLEU;
        } else if (mnemonic.equalsIgnoreCase("BNE")) {
            return I_BNE;
        } else if (mnemonic.equalsIgnoreCase("BNEZ")) {
            return I_BNEZ;
        } else if (mnemonic.equalsIgnoreCase("BEQZ")) {
            return I_BEQZ;
        } else if (mnemonic.equalsIgnoreCase("CALL")) {
            return I_CALL;
        } else if (mnemonic.equalsIgnoreCase("ECALL")) {
            return I_ECALL;
        } else if (mnemonic.equalsIgnoreCase("EBREAK")) {
            return I_EBREAK;
        } else if (mnemonic.equalsIgnoreCase("FENCE")) {
            return I_FENCE;
        } else if (mnemonic.equalsIgnoreCase("J")) {
            return I_J;
        } else if (mnemonic.equalsIgnoreCase("JR")) {
            return I_JR;
        } else if (mnemonic.equalsIgnoreCase("JALR")) {
            return I_JALR;
        } else if (mnemonic.equalsIgnoreCase("JAL")) {
            return I_JAL;
        } else if (mnemonic.equalsIgnoreCase("LA")) { // load address pseudo instruction
            return I_LA;
        } else if (mnemonic.equalsIgnoreCase("LW")) {
            return I_LW;
        } else if (mnemonic.equalsIgnoreCase("LH")) {
            return I_LH;
        } else if (mnemonic.equalsIgnoreCase("LHU")) {
            return I_LHU;
        } else if (mnemonic.equalsIgnoreCase("LB")) {
            return I_LB;
        } else if (mnemonic.equalsIgnoreCase("LBU")) {
            return I_LBU;
        } else if (mnemonic.equalsIgnoreCase("LI")) {
            return I_LI;
        } else if (mnemonic.equalsIgnoreCase("LUI")) {
            return I_LUI;
        } else if (mnemonic.equalsIgnoreCase("MV")) {
            return I_MV;
        } else if (mnemonic.equalsIgnoreCase("MRET")) {
            return I_MRET;
        } else if (mnemonic.equalsIgnoreCase("NOP")) {
            return I_NOP;
        } else if (mnemonic.equalsIgnoreCase("NOT")) {
            return I_NOT;
        } else if (mnemonic.equalsIgnoreCase("OR")) {
            return I_OR;
        } else if (mnemonic.equalsIgnoreCase("ORI")) {
            return I_ORI;
        } else if (mnemonic.equalsIgnoreCase("RET")) {
            return I_RET;
        }

        // shifts
        else if (mnemonic.equalsIgnoreCase("SLL")) {
            return I_SLL;
        } else if (mnemonic.equalsIgnoreCase("SLLI")) {
            return I_SLLI;
        } else if (mnemonic.equalsIgnoreCase("SRL")) {
            return I_SRL;
        } else if (mnemonic.equalsIgnoreCase("SRLI")) {
            return I_SRLI;
        } else if (mnemonic.equalsIgnoreCase("SRA")) {
            return I_SRA;
        } else if (mnemonic.equalsIgnoreCase("SRAI")) {
            return I_SRAI;
        }
        // set flags
        else if (mnemonic.equalsIgnoreCase("SLT")) {
            return I_SLT;
        } else if (mnemonic.equalsIgnoreCase("SLTI")) {
            return I_SLTI;
        } else if (mnemonic.equalsIgnoreCase("SLTU")) {
            return I_SLTU;
        } else if (mnemonic.equalsIgnoreCase("SLTIU")) {
            return I_SLTIU;
        } else if (mnemonic.equalsIgnoreCase("SEQZ")) {
            return I_SEQZ;
        } else if (mnemonic.equalsIgnoreCase("SNEZ")) {
            return I_SNEZ;
        } else if (mnemonic.equalsIgnoreCase("SLTZ")) {
            return I_SLTZ;
        } else if (mnemonic.equalsIgnoreCase("SGTZ")) {
            return I_SGTZ;
        }
        // subtract
        else if (mnemonic.equalsIgnoreCase("SUB")) {
            return I_SUB;
        } else if (mnemonic.equalsIgnoreCase("SW")) {
            return I_SW;
        } else if (mnemonic.equalsIgnoreCase("SH")) {
            return I_SH;
        } else if (mnemonic.equalsIgnoreCase("SB")) {
            return I_SB;
        }

        else if (mnemonic.equalsIgnoreCase("WFI")) {
            return I_WFI;
        } else if (mnemonic.equalsIgnoreCase("XOR")) {
            return I_XOR;
        } else if (mnemonic.equalsIgnoreCase("XORI")) {
            return I_XORI;
        }

        //
        // RV64 UI 64 bits!!!
        //

        else if (mnemonic.equalsIgnoreCase("ADDIW")) {
            return I_ADDIW;
        } else if (mnemonic.equalsIgnoreCase("ADDW")) {
            return I_ADDW;
        } else if (mnemonic.equalsIgnoreCase("LD")) {
            return I_LD;
        } else if (mnemonic.equalsIgnoreCase("SD")) {
            return I_SD;
        }

        //
        // Zifencei Extension for Instruction-Fetch Fence, Version 2.0
        //

        else if (mnemonic.equalsIgnoreCase("FENCE.I")) {
            return I_FENCEI;
        }

        //
        // Zicsr Extension
        //

        else if (mnemonic.equalsIgnoreCase("CSRR")) {
            return I_CSRR;
        } else if (mnemonic.equalsIgnoreCase("CSRRS")) {
            return I_CSRRS;
        } else if (mnemonic.equalsIgnoreCase("CSRWI")) {
            return I_CSRWI;
        } else if (mnemonic.equalsIgnoreCase("CSRRWI")) {
            return I_CSRRWI;
        } else if (mnemonic.equalsIgnoreCase("CSRW")) {
            return I_CSRW;
        } else if (mnemonic.equalsIgnoreCase("CSRRW")) {
            return I_CSRRW;
        } else if (mnemonic.equalsIgnoreCase("CSRS")) {
            return I_CSRS;
        } else if (mnemonic.equalsIgnoreCase("CSRSI")) {
            return I_CSRSI;
        } else if (mnemonic.equalsIgnoreCase("CSRRSI")) {
            return I_CSRRSI;
        } else if (mnemonic.equalsIgnoreCase("CSRC")) {
            return I_CSRC;
        } else if (mnemonic.equalsIgnoreCase("CSRRC")) {
            return I_CSRRC;
        } else if (mnemonic.equalsIgnoreCase("CSRCI")) {
            return I_CSRCI;
        } else if (mnemonic.equalsIgnoreCase("CSRRCI")) {
            return I_CSRRCI;
        }

        //
        // M Extensions - Multiplication operations
        //

        else if (mnemonic.equalsIgnoreCase("MUL")) {
            return I_MUL;
        } else if (mnemonic.equalsIgnoreCase("DIV")) {
            return I_DIV;
        } else if (mnemonic.equalsIgnoreCase("DIVU")) {
            return I_DIVU;
        } else if (mnemonic.equalsIgnoreCase("REM")) {
            return I_REM;
        } else if (mnemonic.equalsIgnoreCase("REMU")) {
            return I_REMU;
        }

        //
        // V Extension ([R]ISC-[V] [V]ector (= RVV) Vector extension)
        //

        else if (mnemonic.equalsIgnoreCase("VSETVLI")) {
            return I_VSETVLI;
        } else if (mnemonic.equalsIgnoreCase("VLE8.V")) {
            return I_VLE8_V;
        } else if (mnemonic.equalsIgnoreCase("VLE16.V")) {
            return I_VLE16_V;
        } else if (mnemonic.equalsIgnoreCase("VLE32.V")) {
            return I_VLE32_V;
        } else if (mnemonic.equalsIgnoreCase("VLE64.V")) {
            return I_VLE64_V;
        } else if (mnemonic.equalsIgnoreCase("VMSNE.VI")) {
            return I_VMSNE_VI;
        } else if (mnemonic.equalsIgnoreCase("VADD.VV")) {
            return I_VADD_VV;
        } else if (mnemonic.equalsIgnoreCase("VADD.VX")) {
            return I_VADD_VX;
        } else if (mnemonic.equalsIgnoreCase("VADD.VI")) {
            return I_VADD_VI;
        } else if (mnemonic.equalsIgnoreCase("VSE8.V")) {
            return I_VSE8_V;
        } else if (mnemonic.equalsIgnoreCase("VSE16.V")) {
            return I_VSE16_V;
        } else if (mnemonic.equalsIgnoreCase("VSE32.V")) {
            return I_VSE32_V;
        } else if (mnemonic.equalsIgnoreCase("VSE64.V")) {
            return I_VSE64_V;
        } else if (mnemonic.equalsIgnoreCase("VMV.V.I")) {
            return I_VMV_V_I;
        } else if (mnemonic.equalsIgnoreCase("I_VSLL_VV")) {
            return I_VSLL_VV;
        } else if (mnemonic.equalsIgnoreCase("I_VSLL_VX")) {
            return I_VSLL_VX;
        } else if (mnemonic.equalsIgnoreCase("I_VSLL_VI")) {
            return I_VSLL_VI;
        } else if (mnemonic.equalsIgnoreCase("I_VID")) {
            return I_VID;
        }

        //
        // Matrix Extension ([R]ISC-[V] [M]atrix (= RVM) extension)
        //

        else if (mnemonic.equalsIgnoreCase("I_MSETIMLI")) {
            return I_MSETIMLI;
        }
        else if (mnemonic.equalsIgnoreCase("I_MLE32_M")) {
            return I_MLE32_M;
        }
        else if (mnemonic.equalsIgnoreCase("I_MSE32_M")) {
            return I_MSE32_M;
        }

        throw new RuntimeException("Unknown instruction: \"" + mnemonic + "\"");
    }

    public static String toString(final Mnemonic mnemonic) {

        switch (mnemonic) {

            //
            // Custom
            //

            case I_BRK: // custom breakpoint instruction
                return "brk";
            case I_PRINT_REG: // custom print register debug instruction
                return "print_reg";

            //
            // RV32i
            //

            case I_ADD:
                return "add";
            case I_ADDI:
                return "addi";
            case I_ADD1:
                return "add1";

            case I_AND:
                return "and";
            case I_ANDI:
                return "andi";
            case I_AUIPC:
                return "auipc";

            // Note: BGT, BGTU, BLE, and BLEU can be synthesized by reversing the operands
            // to BLT, BLTU, BGE, and BGEU, respectively.
            //
            // https://docs.openhwgroup.org/projects/cva6-user-manual/01_cva6_user/RISCV_Instructions_RV32I.html

            case I_BEQ: // Branch Equal
                return "beq";
            // case I_BEQU: // does not exist!
            // return "bequ";
            case I_BEQZ: // pseudo instruction (Branch if == zero)
                return "beqz";

            case I_BGE:
                return "bge";
            case I_BGEU: // Branch Greater or Equal Unsigned
                return "bgeu";
            case I_BGEZ: // pseudo instruction
                return "bgez";

            case I_BGT: // pseudo instruction, synthesized via BLT!
                return "bgt";
            case I_BGTU: // pseudo instruction, synthesized by BLTU
                return "bgtu";
            case I_BGTZ: // pseudo instruction
                return "bgtz";

            case I_BLE: // pseudo instruction (synthesized by BGE)
                return "ble";
            case I_BLEU: // pseudo instruction (synthesized by BGEU)
                return "bleu";
            case I_BLEZ: // pseudo instruction
                return "blez";

            case I_BLT:
                return "blt";
            case I_BLTU: // Branch Less Than Unsigned
                return "bltu";
            case I_BLTZ: // pseudo instruction
                return "bltz";

            case I_BNE:
                return "bne";
            case I_BNEU: // pseudo instruction
                return "bneu";
            case I_BNEZ: // pseudo instruction
                return "bnez";

            case I_CALL: // pseudo instruction
                return "call";

            case I_ECALL:
                return "ecall";
            case I_EBREAK:
                return "ebreak";

            case I_FENCE:
                return "fence";

            case I_J: // pseudo instruction
                return "j";
            case I_JR:
                return "jr";
            case I_JALR:
                return "jalr";
            case I_JAL:
                return "jal";

            case I_LA: // pseudo instruction
                return "la";
            case I_LW:
                return "lw";
            case I_LH:
                return "lh";
            case I_LHU:
                return "lhu";
            case I_LB:
                return "lb";
            case I_LBU:
                return "lbu";
            case I_LI: // pseudo instruction
                return "li";
            case I_LUI:
                return "lui";

            case I_MV:
                return "mv";
            case I_MRET:
                return "mret";

            case I_NOP:
                return "nop";
            case I_NOT:
                return "not";

            case I_OR:
                return "or";
            case I_ORI:
                return "ori";

            case I_RET: // pseudo instruction
                return "ret";

            // shifts
            case I_SLL:
                return "sll";
            case I_SLLI:
                return "slli";
            case I_SRA:
                return "sra";
            case I_SRAI:
                return "srai";
            case I_SRL:
                return "srl";
            case I_SRLI:
                return "srli";
            // set flags
            case I_SLT: // https://www.reddit.com/r/RISCV/comments/1bi03h4/whats_the_purpose_of_sltslti/?rdt=37367
                return "slt";
            case I_SLTI:
                return "slti";
            case I_SLTU:
                return "sltu";
            case I_SLTIU:
                return "sltiu";
            case I_SEQZ:
                return "seqz";
            case I_SNEZ:
                return "snez";
            case I_SLTZ:
                return "sltz";
            case I_SGTZ:
                return "sgtz";
            // subtract
            case I_SUB:
                return "sub";
            // stores
            case I_SW:
                return "sw";
            case I_SH:
                return "sh";
            case I_SB:
                return "sb";

            case I_WFI:
                return "wfi";

            case I_XOR:
                return "xor";
            case I_XORI:
                return "xori";

            // case I_PUTS:
            //     return "puts";

            //
            // RV64 UI 64 bits
            //

            case I_ADDIW:
                return "addiw";
            case I_ADDW:
                return "addw";
            case I_LD:
                return "ld";
            case I_SD:
                return "sd";

            //
            // Zifencei Extension for Instruction-Fetch Fence, Version 2.0
            //

            case I_FENCEI:
                return "fence.i";

            //
            // Zicsr Extension
            //

            case I_CSRR:
                return "csrr";
            case I_CSRRS:
                return "csrrs";
            case I_CSRWI:
                return "csrwi";
            case I_CSRRWI:
                return "csrrwi";
            case I_CSRW:
                return "csrw";
            case I_CSRRW:
                return "csrrw";
            case I_CSRS:
                return "csrs";
            case I_CSRSI:
                return "csrsi";
            case I_CSRRSI:
                return "csrrsi";
            case I_CSRC:
                return "csrc";
            case I_CSRRC:
                return "csrrc";
            case I_CSRCI:
                return "csrci";
            case I_CSRRCI:
                return "csrrci";

            //
            // M Extension (Multiplication Operations)
            //

            case I_MUL:
                return "mul";
            case I_MULH:
                return "mulh";
            case I_MULHU:
                return "mulhu";
            case I_DIV:
                return "div";
            case I_DIVU:
                return "divu";
            case I_REM:
                return "rem";
            case I_REMU:
                return "remu";

            //
            // F Extension (Floating Point)
            //

            case I_FSW:
                return "fsw";

            //
            // V Extension (RVV Vektor extension)
            //

            case I_VSETVLI:
                return "vsetvli";
            case I_VSETIVLI:
                return "vsetivli";
            case I_VLE8_V:
                return "vle8.v";
            case I_VLE16_V:
                return "vle16.v";
            case I_VLE32_V:
                return "vle32.v";
            case I_VLE64_V:
                return "vle64.v";
            case I_VMSNE_VI:
                return "vmsne.vi";
            case I_VADD_VV:
                return "vadd.vv";
            case I_VADD_VX:
                return "vadd.vx";
            case I_VADD_VI:
                return "vadd.vi";
            case I_VSE8_V:
                return "vse8.v";
            case I_VSE16_V:
                return "vse16.v";
            case I_VSE32_V:
                return "vse32.v";
            case I_VSE64_V:
                return "vse64.v";
            case I_VMV_V_I:
                return "vmv.v.i";
            case I_VSLL_VV:
                return "vsll.vv";
            case I_VSLL_VX:
                return "vsll.vx";
            case I_VSLL_VI:
                return "vsll.vi";
            case I_VID:
                return "vid";

            //
            // Matrix Extension ([R]ISC-[V] [M]atrix (= RVM) extension)
            //

            case I_MSETIMLI:
                return "I_MSETIMLI";
            case I_MLE32_M:
                return "I_MLE32_M";
            case I_MSE32_M:
                return "I_MSE32_M";

            default:
                throw new RuntimeException("Unknown instruction: \"" + mnemonic + "\"");
        }
    }

}
