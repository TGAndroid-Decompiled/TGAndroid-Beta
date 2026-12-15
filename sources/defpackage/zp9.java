package defpackage;
public final class zp9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final int c;

    public zp9(jr9 jr9Var, int i, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.l4(i);
                return;
            case 1:
                jr9Var.k4(i);
                return;
            case 2:
                jr9Var.m4(i);
                return;
            default:
                jr9Var.scrollBy(0, i);
                return;
        }
    }
}
