package defpackage;
public final class yl8 implements Runnable {
    public final byte a;
    public final am8 b;

    public yl8(am8 am8Var, byte b) {
        this.a = b;
        this.b = am8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                am8Var.d.a(false);
                return;
            default:
                Runnable runnable = am8Var.I;
                am8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = am8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
