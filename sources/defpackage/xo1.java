package defpackage;
public final class xo1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final long c;
    public final long d;

    public xo1(wx1 wx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.ca(j2, j);
                return;
            default:
                wx1Var.A9(j2, j);
                return;
        }
    }
}
