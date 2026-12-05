package defpackage;
public final class ye2 implements Runnable {
    public final byte a;
    public final gf2 b;
    public final long c;

    public ye2(gf2 gf2Var, long j, byte b) {
        this.a = b;
        this.b = gf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.n = j;
                gf2Var.r = true;
                gf2Var.d0();
                return;
            default:
                gf2Var.i0(j);
                return;
        }
    }
}
