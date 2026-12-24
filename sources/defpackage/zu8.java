package defpackage;
public final class zu8 implements Runnable {
    public final byte a;
    public final cv8 b;

    public zu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.invalidate();
                return;
            default:
                fd9 fd9Var = cv8Var.I;
                fd9Var.getAnimatedDrawable().J(0, true, false);
                fd9Var.d();
                return;
        }
    }
}
