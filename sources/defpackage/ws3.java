package defpackage;
public final class ws3 implements Runnable {
    public final byte a;
    public final ct3 b;

    public ws3(ct3 ct3Var, byte b) {
        this.a = b;
        this.b = ct3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                ct3Var.b();
                return;
            case 1:
                ct3Var.e = false;
                zs3 zs3Var = ct3Var.s;
                if (zs3Var != null) {
                    zs3Var.a(true);
                    ct3Var.s = null;
                }
                bt3 bt3Var = ct3Var.n;
                if (bt3Var != null) {
                    bt3Var.a();
                }
                ct3Var.c = false;
                ct3Var.d();
                return;
            default:
                if (ct3Var.c && ct3Var.r != null) {
                    ct3Var.n.b(2131624012, 3500, fi6.N0("VideoConvertFail"));
                    ct3Var.c = false;
                    ct3Var.d();
                    return;
                }
                return;
        }
    }
}
