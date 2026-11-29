package defpackage;
public final class z33 implements Runnable {
    public final byte a;
    public final c43 b;
    public final Throwable c;

    public z33(c43 c43Var, Throwable th, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(new y23(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    o33Var2.a(new a23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
        }
    }
}
