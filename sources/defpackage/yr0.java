package defpackage;
public final class yr0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public yr0(long j, long j2, long j3, ob2 ob2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ob2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                as0 as0Var = (as0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                as0Var.c(j2, j3, j, true);
                alf.c(as0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                c91.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                c91.p0 = valueOf;
                ((ob2) obj).a(c91.o0, valueOf);
                return;
        }
    }

    public yr0(as0 as0Var, long j, long j2, long j3) {
        this.e = as0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
