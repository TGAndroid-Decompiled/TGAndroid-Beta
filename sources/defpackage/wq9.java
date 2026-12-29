package defpackage;
public final class wq9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final int c;

    public wq9(fs9 fs9Var, int i, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.n4(i);
                return;
            case 1:
                fs9Var.m4(i);
                return;
            case 2:
                fs9Var.o4(i);
                return;
            default:
                fs9Var.scrollBy(0, i);
                return;
        }
    }
}
