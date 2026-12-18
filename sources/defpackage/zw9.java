package defpackage;
public final class zw9 implements Runnable {
    public final byte a;
    public final ky9 b;
    public final int c;

    public zw9(ky9 ky9Var, int i, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.l4(i);
                return;
            case 1:
                ky9Var.k4(i);
                return;
            case 2:
                ky9Var.m4(i);
                return;
            default:
                ky9Var.scrollBy(0, i);
                return;
        }
    }
}
