package defpackage;
public final class xh6 implements Runnable {
    public final byte a;
    public final bi6 b;

    public xh6(bi6 bi6Var, byte b) {
        this.a = b;
        this.b = bi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                bi6Var.b();
                return;
            case 1:
                bi6Var.v(new vbd(), false);
                return;
            default:
                bi6Var.c();
                return;
        }
    }
}
