package defpackage;
public final class yf7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final p7d c;

    public yf7(mk7 mk7Var, p7d p7dVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = p7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p7d p7dVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                if (p7dVar != null) {
                    mk7Var.w5 = p7dVar;
                    mk7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
            default:
                ei7 ei7Var = mk7Var.v5;
                if (p7dVar != null) {
                    mk7Var.w5 = p7dVar;
                    mk7Var.getNotificationCenter().k(356, new Object[0]);
                }
                nm.r(ei7Var);
                nm.i3(ei7Var, 3600010L);
                return;
        }
    }
}
