    .section .text

    .globl _start

_start:
    add x3,x1,x2
    sub x3,x1,x2
    xor x3,x1,x2
    addi x5,x1,100
    lw x5,16(x1)
    sw x2,16(x1)
    beq x1,x2,10
    bne x1,x2,10
    jal x1,10
    jalr x1,0(x5)