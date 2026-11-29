package defpackage;
public final class wj9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final int c;

    public wj9(hl9 hl9Var, int i, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.g4(i);
                return;
            case 1:
                hl9Var.f4(i);
                return;
            case 2:
                hl9Var.h4(i);
                return;
            default:
                hl9Var.scrollBy(0, i);
                return;
        }
    }
}
