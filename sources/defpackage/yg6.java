package defpackage;
public final class yg6 implements Runnable {
    public final byte a;
    public final jh6 b;
    public final int c;

    public yg6(jh6 jh6Var, int i, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6Var.P = false;
                jh6Var.j(i);
                return;
            case 1:
                jh6Var.P = false;
                jh6Var.j(i);
                return;
            case 2:
                jh6Var.Z0(i, null, true, null);
                return;
            default:
                jh6Var.Z0(i, null, true, null);
                return;
        }
    }
}
