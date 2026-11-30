package defpackage;
public final class xb4 implements Runnable {
    public final byte a;
    public final cc4 b;

    public xb4(cc4 cc4Var, byte b) {
        this.a = b;
        this.b = cc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cc4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = cc4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
