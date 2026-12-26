package com.mycompany.decoder;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import com.mycompany.data.AsmLine;
import com.mycompany.data.Six502Mnemonic;

public class Six502DecoderTest {

    @Test
    public void testDecode() {

        int instruction = Six502Mnemonic.I_CLD.getOpcode();

        Six502Decoder six502Decoder = new Six502Decoder();
        List<AsmLine<?>> asmLines = six502Decoder.decode(instruction);

        AsmLine<?> asmLine = asmLines.get(0);

        assertEquals(Six502Mnemonic.I_CLD, asmLine.six502Mnemonic);

    }

    @Test
    public void testGetInstruction() {

        // ARRANGE

        Six502Decoder six502Decoder = new Six502Decoder();

        List<Six502Mnemonic> mnemonics = new ArrayList<>();
        mnemonics.add(Six502Mnemonic.I_CLD);
        mnemonics.add(Six502Mnemonic.I_LDA);

        // ACT + ASSERT

        for (Six502Mnemonic mnemonic : mnemonics) {
            Six502Mnemonic result = six502Decoder.getInstruction(mnemonic.getOpcode());
            assertEquals(mnemonic, result);
        }

    }

    @Test
    public void testLDAImm() {

        int opcode = 0xe8;

        // ARRANGE

        Six502Decoder six502Decoder = new Six502Decoder();

        Six502Mnemonic result = six502Decoder.getInstruction(opcode);
        assertEquals(Six502Mnemonic.I_LDA_IMMEDIATE, result);
    }
}
