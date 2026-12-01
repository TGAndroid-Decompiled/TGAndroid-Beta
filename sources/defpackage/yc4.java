package defpackage;
public final class yc4 implements Runnable {
    public final byte a;
    public final fd4 b;
    public final ed4 c;

    public yc4(fd4 fd4Var, ed4 ed4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = ed4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.c;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                fd4Var.k(ed4Var, null);
                ed4Var.f.freeResources();
                return;
            default:
                ed4Var.l = null;
                fd4Var.H0.remove(ed4Var);
                ed4Var.k = true;
                return;
        }
    }
}
