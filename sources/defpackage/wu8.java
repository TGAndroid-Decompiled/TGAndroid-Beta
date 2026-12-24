package defpackage;
public final class wu8 implements Runnable {
    public final byte a;
    public final yu8 b;

    public wu8(yu8 yu8Var, byte b) {
        this.a = b;
        this.b = yu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu8 yu8Var = this.b;
        switch (b) {
            case 0:
                yu8Var.d.a(false);
                return;
            default:
                Runnable runnable = yu8Var.L;
                yu8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = yu8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
