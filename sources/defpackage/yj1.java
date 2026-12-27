package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yj1 implements qhe {
    public final byte a;
    public final uk1 b;

    public yj1(uk1 uk1Var, byte b) {
        this.a = b;
        this.b = uk1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uk1 uk1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                uk1Var.I = wallPaper;
                uk1Var.J = wallPaper;
                uk1Var.K = wallPaper;
                uk1Var.m1(false);
                uk1Var.p1(false);
                an.i3(new zj1(uk1Var, (byte) 0), 350L);
                return;
            case 1:
                uk1Var.f1((uj1) obj);
                return;
            default:
                uk1Var.l1((opc) obj);
                return;
        }
    }
}
