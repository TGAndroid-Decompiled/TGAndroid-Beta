package defpackage;
public final class xe0 implements Runnable {
    public final byte a;
    public final sx4 b;
    public final Object c;

    public xe0(sx4 sx4Var, Object obj, byte b) {
        this.a = b;
        this.b = sx4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                if (sx4Var.a == 0) {
                    sx4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = sx4Var.a - 1;
                sx4Var.a = i;
                if (i == 0) {
                    sx4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
