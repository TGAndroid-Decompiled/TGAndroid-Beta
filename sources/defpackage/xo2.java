package defpackage;
public final class xo2 implements Runnable {
    public final byte a;
    public final dp2 b;
    public final long c;

    public xo2(dp2 dp2Var, long j, byte b) {
        this.a = b;
        this.b = dp2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                dp2Var.a0(j);
                return;
            default:
                dp2Var.presentFragment(zv1.ha(j));
                return;
        }
    }
}
