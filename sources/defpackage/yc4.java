package defpackage;
public final class yc4 implements Runnable {
    public final byte a;
    public final dd4 b;

    public yc4(dd4 dd4Var, byte b) {
        this.a = b;
        this.b = dd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd4 dd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = dd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = dd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
