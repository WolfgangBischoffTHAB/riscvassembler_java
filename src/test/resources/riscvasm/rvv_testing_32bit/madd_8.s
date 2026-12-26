    .text
    .global main
main:
    la              a0, mdata_start

    # Assumption: VLEN=128 == 128bit register. Means 16 8bit values fit into the register.

    # li              t0, 8
    # vsetvli         t0, t0, e8,m2,tu,mu
    # vsetvli         t0, t0, e8,m1,tu,mu
    # vsetvli         t0, t0, e8,mf2,tu,mu
    # vsetvli         t0, t0, e8,mf4,tu,mu
    # vsetvli         t0, t0, e8,mf8,tu,mu

    # li              t0, 16
    # vsetvli         t0, t0, e8,m2,tu,mu
    # vsetvli         t0, t0, e8,m1,tu,mu
    # vsetvli         t0, t0, e8,mf2,tu,mu
    # vsetvli         t0, t0, e8,mf4,tu,mu
    # vsetvli         t0, t0, e8,mf8,tu,mu

    # AMD application matrix dimension
    li              t0, 32
    # msetmdi         t0, t0, e8,m2,tu,mu
    msetmdi         t0, t0, e8,m1,tu,mu
    # msetmdi         t0, t0, e8,mf2,tu,mu

    #
    # perform a single iteration of strip-mining only!
    # The matrix engine will use the ALU-nodes it has.
    # If the matrix is larger, only the first batch is processed!
    #

    # load scalar to add to the matrix
    li              t0, 1

    # load the matrix from an address contained in a0
    mle8.v          v0, (a0)
    # perform the scalar addition
    madd.vx         v0, v0, t0
    # store matrix back
    mse8.v          v0, (a0)

    la              a0, mdata_start
    la              a1, mdata_end
    ret


    .data
    .align 10
    .global mdata_start
    .global mdata_end
mdata_start:
    .word           0x323b3f47
    .word           0x47434b3a
    .word           0x302f2e32
    .word           0xe8404a51
    .word           0x3f44383b
    .word           0x37424d54
    .word           0x5e4b5049
    .word           0x4c4c4c4a
    .word           0x4a505f3e
    .word           0x485e5455
    .word           0x4d4c4a41
    .word           0x373b5451
    .word           0x41454c45
    .word           0x3a3e3738
    .word           0x312f2e2f
    .word           0x3d433f45
    .word           0x46424949
    .word           0x494a4d51
    .word           0x49413c38
    .word           0x3e514143
    .word           0x47525353
    .word           0x514e5052
    .word           0x525a5b58
    .word           0x5e575254
    .word           0x56545058
    .word           0x5a534947
    .word           0x4744544f
    .word           0x4e515051
    .word           0x5a4b4545
    .word           0x454c4342
    .word           0x40504a3f
    .word           0x4448535a
mdata_end:

    .align 10
    .global mref_start
    .global mref_end
mref_start:
    .word           0x333c4048
    .word           0x48444c3b
    .word           0x31302f33
    .word           0xe9414b52
    .word           0x3f44383b
    .word           0x37424d54
    .word           0x5e4b5049
    .word           0x4c4c4c4a
    .word           0x4a505f3e
    .word           0x485e5455
    .word           0x4d4c4a41
    .word           0x373b5451
    .word           0x41454c45
    .word           0x3a3e3738
    .word           0x312f2e2f
    .word           0x3d433f45
    .word           0x46424949
    .word           0x494a4d51
    .word           0x49413c38
    .word           0x3e514143
    .word           0x47525353
    .word           0x514e5052
    .word           0x525a5b58
    .word           0x5e575254
    .word           0x56545058
    .word           0x5a534947
    .word           0x4744544f
    .word           0x4e515051
    .word           0x5a4b4545
    .word           0x454c4342
    .word           0x40504a3f
    .word           0x4448535a
mref_end:
