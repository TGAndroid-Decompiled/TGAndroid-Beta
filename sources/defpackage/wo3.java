package defpackage;
public final class wo3 implements Runnable {
    public final byte a;
    public final cp3 b;
    public final String c;

    public wo3(cp3 cp3Var, String str, byte b) {
        this.a = b;
        this.b = cp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cp3 cp3Var = this.b;
        switch (b) {
            case 0:
                cp3Var.D(str);
                return;
            default:
                cp3Var.L = str;
                zn3 zn3Var = new zn3(o9c.z0(o9c.E0(str, null, null)), 0L, null, false);
                zn3Var.e = str;
                zn3Var.f = 2131232496;
                cp3Var.c(zn3Var);
                return;
        }
    }
}
