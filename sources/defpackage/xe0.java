package defpackage;
public final class xe0 implements Runnable {
    public final byte a;
    public final kx4 b;
    public final Object c;

    public xe0(kx4 kx4Var, Object obj, byte b) {
        this.a = b;
        this.b = kx4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                if (kx4Var.a == 0) {
                    kx4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = kx4Var.a - 1;
                kx4Var.a = i;
                if (i == 0) {
                    kx4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
