package defpackage;
public final class zh4 implements Runnable {
    public final byte a;
    public final bi4 b;

    public zh4(bi4 bi4Var, byte b) {
        this.a = b;
        this.b = bi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi4 bi4Var = this.b;
        switch (b) {
            case 0:
                bi4Var.d();
                return;
            case 1:
                bi4Var.a();
                return;
            default:
                bi4Var.b(bi4Var.E);
                return;
        }
    }
}
