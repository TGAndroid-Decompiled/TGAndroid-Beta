package defpackage;
public final class zd0 implements Runnable {
    public final byte a;
    public final sv4 b;
    public final Object c;

    public zd0(sv4 sv4Var, Object obj, byte b) {
        this.a = b;
        this.b = sv4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sv4 sv4Var = this.b;
        switch (b) {
            case 0:
                if (sv4Var.a == 0) {
                    sv4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = sv4Var.a - 1;
                sv4Var.a = i;
                if (i == 0) {
                    sv4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
