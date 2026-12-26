package com.mycompany.decoder;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.common.ByteArrayUtil;
import com.mycompany.data.AsmLine;
import com.mycompany.data.Six502Mnemonic;
import com.mycompany.memory.Memory;

public class Six502Decoder implements Decoder {

    public Memory memory;

    @Override
    public List<AsmLine<?>> decode(long address) {

        // int instruction = memory.readWord((int) address, Decoder.byteOrder);

        int firstByte = memory.readByte(address);

        getInstruction(firstByte);

        List<AsmLine<?>> asmLines = new ArrayList<>();

        return asmLines;
    }

    public Six502Mnemonic getInstruction(int opcode) {
        return Six502Mnemonic.fromByte(opcode);
    }

}
