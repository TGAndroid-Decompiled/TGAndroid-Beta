package defpackage;
public final class x35 implements Runnable {
    public final byte a;
    public final w04 b;
    public final int c;

    public x35(w04 w04Var, int i, byte b) {
        this.a = b;
        this.b = w04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        w04 w04Var = this.b;
        switch (b) {
            case 0:
                x07 x07Var = ((z35) ((uo3) w04Var.f).d).d;
                if (x07Var != null) {
                    x07Var.j(i);
                    return;
                }
                return;
            default:
                x07 x07Var2 = ((z35) ((uo3) w04Var.f).d).d;
                if (x07Var2 != null) {
                    x07Var2.k(i);
                    return;
                }
                return;
        }
    }
}
