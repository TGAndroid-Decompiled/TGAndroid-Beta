package defpackage;
public final class xs5 implements Runnable {
    public final byte a;
    public final at5 b;

    public xs5(at5 at5Var, byte b) {
        this.a = b;
        this.b = at5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        at5 at5Var = this.b;
        switch (b) {
            case 0:
                h11 h11Var = at5Var.A;
                if (h11Var != null) {
                    at5Var.a.g(h11Var);
                    at5Var.A = null;
                    return;
                }
                return;
            default:
                at5Var.a(null, true, null);
                return;
        }
    }
}
