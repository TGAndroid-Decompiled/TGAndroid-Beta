package defpackage;
public final class xh0 implements Runnable {
    public final byte a;
    public final zh0 b;

    public xh0(zh0 zh0Var, byte b) {
        this.a = b;
        this.b = zh0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh0 zh0Var = this.b;
        switch (b) {
            case 0:
                zh0Var.a(null, false);
                return;
            default:
                zh0Var.b(true);
                return;
        }
    }
}
