package defpackage;
public final class zo1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final long c;
    public final long d;

    public zo1(yx1 yx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.ba(j2, j);
                return;
            default:
                yx1Var.z9(j2, j);
                return;
        }
    }
}
