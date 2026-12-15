package defpackage;
public final class ze4 implements Runnable {
    public final byte a;
    public final gf4 b;
    public final ff4 c;

    public ze4(gf4 gf4Var, ff4 ff4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = ff4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff4 ff4Var = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                gf4Var.k(ff4Var, null);
                ff4Var.f.freeResources();
                return;
            default:
                ff4Var.l = null;
                gf4Var.H0.remove(ff4Var);
                ff4Var.k = true;
                return;
        }
    }
}
