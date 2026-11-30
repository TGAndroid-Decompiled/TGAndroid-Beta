package defpackage;
public final class x13 implements Runnable {
    public final byte a;
    public final b23 b;
    public final g13 c;

    public x13(b23 b23Var, g13 g13Var, byte b) {
        this.a = b;
        this.b = b23Var;
        this.c = g13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        b23 b23Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = b23Var.f;
                if (s23Var != null) {
                    s23Var.a(obj);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = b23Var.f;
                if (s23Var2 != null) {
                    if (obj == null) {
                        obj = new f13("No provider data returned", (byte) 2);
                    }
                    s23Var2.a(obj);
                    return;
                }
                xt5.e("callback");
                throw null;
        }
    }
}
