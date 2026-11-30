package defpackage;
public final class yl1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final long c;
    public final long d;

    public yl1(cv1 cv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.T9(j2, j);
                return;
            default:
                cv1Var.r9(j2, j);
                return;
        }
    }
}
