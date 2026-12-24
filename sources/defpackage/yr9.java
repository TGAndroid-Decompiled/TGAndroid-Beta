package defpackage;
public final class yr9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final int c;

    public yr9(ht9 ht9Var, int i, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.m4(i);
                return;
            case 1:
                ht9Var.l4(i);
                return;
            case 2:
                ht9Var.n4(i);
                return;
            default:
                ht9Var.scrollBy(0, i);
                return;
        }
    }
}
