package defpackage;
public final class we0 implements Runnable {
    public final byte a;
    public final ix4 b;
    public final Object c;

    public we0(ix4 ix4Var, Object obj, byte b) {
        this.a = b;
        this.b = ix4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ix4 ix4Var = this.b;
        switch (b) {
            case 0:
                if (ix4Var.a == 0) {
                    ix4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = ix4Var.a - 1;
                ix4Var.a = i;
                if (i == 0) {
                    ix4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
