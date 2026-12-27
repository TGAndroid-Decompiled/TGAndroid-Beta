package defpackage;
public final class zd8 implements Runnable {
    public final byte a;
    public final ce8 b;

    public zd8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.c = null;
                c89 c89Var = ce8Var.a;
                if (c89Var != null) {
                    c89Var.n2();
                    return;
                }
                return;
            default:
                ce8Var.b();
                return;
        }
    }
}
