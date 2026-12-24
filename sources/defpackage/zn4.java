package defpackage;
public final class zn4 implements Runnable {
    public final byte a;
    public final ao4 b;

    public zn4(ao4 ao4Var, byte b) {
        this.a = b;
        this.b = ao4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ao4 ao4Var = this.b;
        switch (b) {
            case 0:
                ao4Var.d();
                return;
            case 1:
                ao4Var.a();
                return;
            default:
                ao4Var.b(ao4Var.H);
                return;
        }
    }
}
