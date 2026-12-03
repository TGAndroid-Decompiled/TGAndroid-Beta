package defpackage;
public final class zm1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final long c;
    public final long d;

    public zm1(cw1 cw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.U9(j2, j);
                return;
            default:
                cw1Var.s9(j2, j);
                return;
        }
    }
}
