package defpackage;
public final class ww3 implements Runnable {
    public final byte a;
    public final cx3 b;

    public ww3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                cx3Var.b();
                return;
            case 1:
                cx3Var.e = false;
                zw3 zw3Var = cx3Var.s;
                if (zw3Var != null) {
                    zw3Var.a(true);
                    cx3Var.s = null;
                }
                bx3 bx3Var = cx3Var.n;
                if (bx3Var != null) {
                    bx3Var.a();
                }
                cx3Var.c = false;
                cx3Var.d();
                return;
            default:
                if (cx3Var.c && cx3Var.r != null) {
                    cx3Var.n.b(2131624012, 3500, xo6.N0("VideoConvertFail"));
                    cx3Var.c = false;
                    cx3Var.d();
                    return;
                }
                return;
        }
    }
}
