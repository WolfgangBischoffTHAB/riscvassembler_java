                            * = $0000
0000   D8         L0000     CLD
0001   A9 00                LDA #$00
0003   85 00                STA L0000
0005   A9 F6                LDA #$F6
0007   85 01                STA $01
0009   20 6F 08             JSR $086F
000C   20 42 08             JSR $0842
000F   20 25 08             JSR $0825
0012   20 31 08             JSR $0831
0015   20 36 08             JSR $0836
0018   A9 03                LDA #$03
001A   8D 01 FF             STA $FF01
001D   A9 01                LDA #$01
001F   8D 00 FF             STA $FF00
0022   6C 00 00             JMP (L0000)
0025   A0 00                LDY #$00
0027   F0 07                BEQ L0030
0029   A9 31                LDA #$31
002B   A2 08                LDX #$08
002D   4C 92 08             JMP $0892
0030   60         L0030     RTS
0031   A2 00                LDX #$00
0033   A9 01                LDA #$01
0035   60                   RTS
0036   A0 00                LDY #$00
0038   F0 07                BEQ L0041
003A   A9 92                LDA #$92
003C   A2 08                LDX #$08
003E   4C 92 08             JMP $0892
0041   60         L0041     RTS
0042   A9 92                LDA #$92
0044   85 08                STA $08
0046   A9 08                LDA #$08
0048   85 09                STA $09
004A   A9 92                LDA #$92
004C   85 0A                STA $0A
004E   A9 08                LDA #$08
0050   85 0B                STA $0B
0052   A2 DA                LDX #$DA
0054   A9 FF                LDA #$FF
0056   85 10                STA $10
0058   A0 00                LDY #$00
005A   E8         L005A     INX
005B   F0 0D                BEQ L006A
005D   B1 08      L005D     LDA ($08),Y
005F   91 0A                STA ($0A),Y
0061   C8                   INY
0062   D0 F6                BNE L005A
0064   E6 09                INC $09
0066   E6 0B                INC $0B
0068   D0 F0                BNE L005A
006A   E6 10      L006A     INC $10
006C   D0 EF                BNE L005D
006E   60                   RTS
006F   A9 B7                LDA #$B7
0071   85 08                STA $08
0073   A9 08                LDA #$08
0075   85 09                STA $09
0077   A9 00                LDA #$00
0079   A8                   TAY
007A   A2 00                LDX #$00
007C   F0 0A                BEQ L0088
007E   91 08      L007E     STA ($08),Y
0080   C8                   INY
0081   D0 FB                BNE L007E
0083   E6 09                INC $09
0085   CA                   DEX
0086   D0 F6                BNE L007E
0088   C0 00      L0088     CPY #$00
008A   F0 05                BEQ L0091
008C   91 08                STA ($08),Y
008E   C8                   INY
008F   D0 F7                BNE L0088
0091   60         L0091     RTS
0092   8D A0 08             STA $08A0
0095   8E A1 08             STX $08A1
0098   8D A7 08             STA $08A7
009B   8E A8 08             STX $08A8
009E   88         L009E     DEY
009F   B9 FF FF             LDA $FFFF,Y
00A2   8D B1 08             STA $08B1
00A5   88                   DEY
00A6   B9 FF FF             LDA $FFFF,Y
00A9   8D B0 08             STA $08B0
00AC   8C B3 08             STY $08B3
00AF   20 FF FF             JSR $FFFF
00B2   A0 FF                LDY #$FF
00B4   D0 E8                BNE L009E
00B6   60                   RTS
                            .END

;auto-generated symbols and labels
 L0000        $00
 L0030        $30
 L0041        $41
 L006A        $6A
 L005A        $5A
 L005D        $5D
 L0088        $88
 L007E        $7E
 L0091        $91
 L009E        $9E