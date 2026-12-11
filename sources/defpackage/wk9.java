package defpackage;
public final class wk9 implements Runnable {
    public final byte a;
    public final zk9 b;

    public wk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                sk9 sk9Var = zk9Var.c;
                if (!sk9Var.k.isEmpty()) {
                    sk9Var.k.clear();
                    sk9Var.q();
                    return;
                }
                return;
            case 1:
                sk9 sk9Var2 = zk9Var.c;
                if (!sk9Var2.l.isEmpty()) {
                    sk9Var2.l.clear();
                    sk9Var2.q();
                    return;
                }
                return;
            case 2:
                sk9 sk9Var3 = zk9Var.c;
                if (!sk9Var3.m.isEmpty()) {
                    sk9Var3.m.clear();
                    sk9Var3.q();
                    return;
                }
                return;
            case 3:
                zk9Var.c.v(rk9.b);
                return;
            case 4:
                zk9Var.c.v(rk9.d);
                return;
            default:
                zk9Var.c.v(rk9.e);
                return;
        }
    }
}
