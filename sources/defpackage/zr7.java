package defpackage;
public final class zr7 implements Runnable {
    public final byte a;
    public final ls7 b;
    public final long c;
    public final long d;

    public zr7(ls7 ls7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ls7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.G = j2;
                ls7Var.H = j;
                return;
            default:
                ls7Var.i(j2, j);
                return;
        }
    }
}
