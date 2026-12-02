package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wf2 implements mwb {
    public final byte a;
    public final xf2 b;

    public wf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                eg2 eg2Var = xf2Var.a;
                eg2Var.N1.d();
                eg2Var.dismiss();
                return;
            default:
                eg2 eg2Var2 = xf2Var.a;
                eg2Var2.N1.d();
                eg2Var2.dismiss();
                return;
        }
    }
}
