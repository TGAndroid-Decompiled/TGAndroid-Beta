package defpackage;
public final class xf0 implements Runnable {
    public final byte a;
    public final sz4 b;
    public final Object c;

    public xf0(sz4 sz4Var, Object obj, byte b) {
        this.a = b;
        this.b = sz4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sz4 sz4Var = this.b;
        switch (b) {
            case 0:
                if (sz4Var.a == 0) {
                    sz4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = sz4Var.a - 1;
                sz4Var.a = i;
                if (i == 0) {
                    sz4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
