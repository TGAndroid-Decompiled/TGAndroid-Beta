package defpackage;
public final class zf8 implements Runnable {
    public final byte a;
    public final bg8 b;

    public zf8(bg8 bg8Var, byte b) {
        this.a = b;
        this.b = bg8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bg8 bg8Var = this.b;
        switch (b) {
            case 0:
                bg8Var.d.a(false);
                return;
            default:
                Runnable runnable = bg8Var.I;
                bg8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = bg8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
