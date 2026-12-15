package defpackage;
public final class ys3 implements Runnable {
    public final byte a;
    public final et3 b;

    public ys3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                et3Var.b();
                return;
            case 1:
                et3Var.e = false;
                bt3 bt3Var = et3Var.s;
                if (bt3Var != null) {
                    bt3Var.a(true);
                    et3Var.s = null;
                }
                dt3 dt3Var = et3Var.n;
                if (dt3Var != null) {
                    dt3Var.a();
                }
                et3Var.c = false;
                et3Var.d();
                return;
            default:
                if (et3Var.c && et3Var.r != null) {
                    et3Var.n.b(2131624012, 3500, hi6.N0("VideoConvertFail"));
                    et3Var.c = false;
                    et3Var.d();
                    return;
                }
                return;
        }
    }
}
