package defpackage;
public final class wl9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final int c;

    public wl9(hn9 hn9Var, int i, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.k4(i);
                return;
            case 1:
                hn9Var.j4(i);
                return;
            case 2:
                hn9Var.l4(i);
                return;
            default:
                hn9Var.scrollBy(0, i);
                return;
        }
    }
}
