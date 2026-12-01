package defpackage;
public final class zs7 implements Runnable {
    public final byte a;
    public final lt7 b;
    public final long c;
    public final long d;

    public zs7(lt7 lt7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = lt7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        lt7 lt7Var = this.b;
        switch (b) {
            case 0:
                lt7Var.G = j2;
                lt7Var.H = j;
                return;
            default:
                lt7Var.i(j2, j);
                return;
        }
    }
}
