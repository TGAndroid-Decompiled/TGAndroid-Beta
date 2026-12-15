package defpackage;
public final class wh6 implements Runnable {
    public final byte a;
    public final hi6 b;
    public final int c;

    public wh6(hi6 hi6Var, int i, byte b) {
        this.a = b;
        this.b = hi6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hi6 hi6Var = this.b;
        switch (b) {
            case 0:
                hi6Var.P = false;
                hi6Var.j(i);
                return;
            case 1:
                hi6Var.P = false;
                hi6Var.j(i);
                return;
            case 2:
                hi6Var.Z0(i, null, true, null);
                return;
            default:
                hi6Var.Z0(i, null, true, null);
                return;
        }
    }
}
