package defpackage;
public final class w48 implements Runnable {
    public final byte a;
    public final h58 b;
    public final long c;
    public final long d;

    public w48(h58 h58Var, long j, long j2, byte b) {
        this.a = b;
        this.b = h58Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.J = j2;
                h58Var.K = j;
                return;
            default:
                h58Var.i(j2, j);
                return;
        }
    }
}
