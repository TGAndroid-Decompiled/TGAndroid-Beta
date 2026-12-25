package defpackage;
public final class zq9 implements Runnable {
    public final byte a;
    public final fr9 b;

    public zq9(fr9 fr9Var, byte b) {
        this.a = b;
        this.b = fr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fr9 fr9Var = this.b;
        switch (b) {
            case 0:
                er9 er9Var = fr9Var.a;
                if (er9Var != null) {
                    er9Var.D();
                    return;
                }
                return;
            case 1:
                fr9Var.c.a(fr9Var.r);
                dr9 dr9Var = fr9Var.d;
                dr9Var.getClass();
                dr9Var.postRunnable(new cr9(dr9Var, (byte) 1));
                fr9Var.d = null;
                return;
            default:
                fr9Var.c.q(fr9Var.y);
                return;
        }
    }
}
