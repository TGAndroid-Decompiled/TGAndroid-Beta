package defpackage;
public final class zc4 implements Runnable {
    public final byte a;
    public final ed4 b;

    public zc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ed4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = ed4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
