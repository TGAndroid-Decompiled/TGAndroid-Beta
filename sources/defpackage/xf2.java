package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xf2 implements lwb {
    public final byte a;
    public final yf2 b;

    public xf2(yf2 yf2Var, byte b) {
        this.a = b;
        this.b = yf2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        yf2 yf2Var = this.b;
        switch (b) {
            case 0:
                fg2 fg2Var = yf2Var.a;
                fg2Var.N1.d();
                fg2Var.dismiss();
                return;
            default:
                fg2 fg2Var2 = yf2Var.a;
                fg2Var2.N1.d();
                fg2Var2.dismiss();
                return;
        }
    }
}
