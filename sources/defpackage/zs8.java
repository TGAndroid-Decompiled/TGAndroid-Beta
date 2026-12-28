package defpackage;
public final class zs8 implements Runnable {
    public final byte a;
    public final ct8 b;

    public zs8(ct8 ct8Var, byte b) {
        this.a = b;
        this.b = ct8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ct8 ct8Var = this.b;
        switch (b) {
            case 0:
                ct8Var.invalidate();
                return;
            default:
                sa9 sa9Var = ct8Var.L;
                sa9Var.getAnimatedDrawable().J(0, true, false);
                sa9Var.d();
                return;
        }
    }
}
