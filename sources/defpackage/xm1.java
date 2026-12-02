package defpackage;
public final class xm1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final long c;
    public final long d;

    public xm1(bw1 bw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.U9(j2, j);
                return;
            default:
                bw1Var.s9(j2, j);
                return;
        }
    }
}
