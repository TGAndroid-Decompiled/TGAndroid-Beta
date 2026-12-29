package defpackage;
public final class xf0 implements Runnable {
    public final byte a;
    public final tz4 b;
    public final Object c;

    public xf0(tz4 tz4Var, Object obj, byte b) {
        this.a = b;
        this.b = tz4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        tz4 tz4Var = this.b;
        switch (b) {
            case 0:
                if (tz4Var.a == 0) {
                    tz4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = tz4Var.a - 1;
                tz4Var.a = i;
                if (i == 0) {
                    tz4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
