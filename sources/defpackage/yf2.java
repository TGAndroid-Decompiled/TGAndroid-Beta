package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yf2 implements iyb {
    public final byte a;
    public final b32 b;
    public final hi1 c;

    public yf2(b32 b32Var, hi1 hi1Var, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = hi1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        hi1 hi1Var = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.d();
                hi1Var.a(wallPaper);
                return;
            default:
                b32Var.d();
                hi1Var.a(wallPaper);
                return;
        }
    }
}
