package defpackage;
public final class z72 implements Runnable {
    public final byte a;
    public final h82 b;
    public final iw5 c;

    public z72(h82 h82Var, iw5 iw5Var, byte b) {
        this.a = b;
        this.b = h82Var;
        this.c = iw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iw5 iw5Var = this.c;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rq2) iw5Var).x();
                } catch (Exception unused) {
                }
                cn.g3(new z72(h82Var, iw5Var, (byte) 1));
                return;
            default:
                h82Var.i0(iw5Var);
                return;
        }
    }
}
