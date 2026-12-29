package defpackage;
public final class yw8 implements Runnable {
    public final byte a;
    public final ex8 b;

    public yw8(ex8 ex8Var, byte b) {
        this.a = b;
        this.b = ex8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex8 ex8Var = this.b;
        switch (b) {
            case 0:
                xl2 xl2Var = ex8Var.h;
                if (xl2Var != null) {
                    xl2Var.close();
                    return;
                }
                return;
            default:
                ex8Var.a();
                return;
        }
    }
}
