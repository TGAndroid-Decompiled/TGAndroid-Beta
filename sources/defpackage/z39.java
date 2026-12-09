package defpackage;
public final class z39 implements Runnable {
    public final byte a;
    public final d49 b;

    public z39(d49 d49Var, byte b) {
        this.a = b;
        this.b = d49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                if (!d49Var.T && !d49Var.S) {
                    d49Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!d49Var.T && !d49Var.S) {
                    dm0.d(d49Var.F, d49Var.h);
                    d49Var.G.d();
                    b0d b0dVar = d49Var.r;
                    z39 z39Var = new z39(d49Var, (byte) 0);
                    vzc vzcVar = b0dVar.E;
                    if (vzcVar != null) {
                        if (vzcVar.b != null) {
                            z39Var.run();
                            return;
                        } else {
                            vzcVar.d = z39Var;
                            return;
                        }
                    }
                    z39Var.run();
                    return;
                }
                return;
        }
    }
}
