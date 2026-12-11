package defpackage;
public final class wr7 implements Runnable {
    public final byte a;
    public final ms7 b;
    public final ns7 c;

    public wr7(ms7 ms7Var, ns7 ns7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = ns7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns7 ns7Var = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.z0(ns7Var.g);
                return;
            case 1:
                ms7Var.z0(ns7Var.h);
                return;
            case 2:
                ms7Var.z0(ns7Var.d);
                return;
            default:
                ms7Var.getClass();
                if (!ns7Var.j) {
                    ns7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        hs7 hs7Var = ms7Var.b[i].g;
                        if (hs7Var != null) {
                            hs7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
