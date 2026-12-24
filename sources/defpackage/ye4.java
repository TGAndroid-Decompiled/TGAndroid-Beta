package defpackage;
public final class ye4 implements Runnable {
    public final byte a;
    public final df4 b;

    public ye4(df4 df4Var, byte b) {
        this.a = b;
        this.b = df4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = df4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = df4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
