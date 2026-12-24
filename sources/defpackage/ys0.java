package defpackage;
public final class ys0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public ys0(long j, long j2, long j3, pc2 pc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = pc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                at0 at0Var = (at0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                at0Var.c(j2, j3, j, true);
                nnf.c(at0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                da1.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                da1.p0 = valueOf;
                ((pc2) obj).a(da1.o0, valueOf);
                return;
        }
    }

    public ys0(at0 at0Var, long j, long j2, long j3) {
        this.e = at0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
