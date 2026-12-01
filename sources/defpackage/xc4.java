package defpackage;
public final class xc4 implements Runnable {
    public final byte a;
    public final ed4 b;
    public final dd4 c;

    public xc4(ed4 ed4Var, dd4 dd4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = dd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd4 dd4Var = this.c;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                ed4Var.k(dd4Var, null);
                dd4Var.f.freeResources();
                return;
            default:
                dd4Var.l = null;
                ed4Var.H0.remove(dd4Var);
                dd4Var.k = true;
                return;
        }
    }
}
