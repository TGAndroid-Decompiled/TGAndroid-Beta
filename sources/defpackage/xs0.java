package defpackage;
public final class xs0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public xs0(long j, long j2, long j3, nc2 nc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = nc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                zs0 zs0Var = (zs0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                zs0Var.c(j2, j3, j, true);
                fmf.c(zs0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                ba1.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                ba1.p0 = valueOf;
                ((nc2) obj).a(ba1.o0, valueOf);
                return;
        }
    }

    public xs0(zs0 zs0Var, long j, long j2, long j3) {
        this.e = zs0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
