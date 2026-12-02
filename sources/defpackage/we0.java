package defpackage;
public final class we0 implements Runnable {
    public final byte a;
    public final jx4 b;
    public final Object c;

    public we0(jx4 jx4Var, Object obj, byte b) {
        this.a = b;
        this.b = jx4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                if (jx4Var.a == 0) {
                    jx4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = jx4Var.a - 1;
                jx4Var.a = i;
                if (i == 0) {
                    jx4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
