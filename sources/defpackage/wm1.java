package defpackage;
public final class wm1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final long c;
    public final long d;

    public wm1(zv1 zv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.V9(j2, j);
                return;
            default:
                zv1Var.t9(j2, j);
                return;
        }
    }
}
