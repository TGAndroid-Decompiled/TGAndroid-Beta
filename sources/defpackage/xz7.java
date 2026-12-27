package defpackage;
public final class xz7 implements Runnable {
    public final byte a;
    public final y08 b;
    public final int c;

    public xz7(y08 y08Var, int i, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = i;
    }

    @Override
    public final void run() {
        t08 t08Var;
        byte b = this.a;
        int i = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.e2(i);
                return;
            case 1:
                if (!y08Var.h && (t08Var = y08Var.b[i].h) != null) {
                    t08Var.post(new xz7(y08Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                y08Var.H1(i);
                return;
            case 3:
                y08Var.J1(i);
                y08Var.H1(i);
                y08Var.e2(i);
                return;
            default:
                y08Var.J1(i);
                y08Var.H1(i);
                y08Var.m2();
                y08Var.j2(i, false);
                return;
        }
    }
}
