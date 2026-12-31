package defpackage;
public final class zr3 implements Runnable {
    public final byte a;
    public final fs3 b;

    public zr3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                fs3Var.b();
                return;
            case 1:
                fs3Var.e = false;
                cs3 cs3Var = fs3Var.s;
                if (cs3Var != null) {
                    cs3Var.a(true);
                    fs3Var.s = null;
                }
                es3 es3Var = fs3Var.n;
                if (es3Var != null) {
                    es3Var.a();
                }
                fs3Var.c = false;
                fs3Var.d();
                return;
            default:
                if (fs3Var.c && fs3Var.r != null) {
                    fs3Var.n.b(2131624012, 3500, rf6.N0("VideoConvertFail"));
                    fs3Var.c = false;
                    fs3Var.d();
                    return;
                }
                return;
        }
    }
}
