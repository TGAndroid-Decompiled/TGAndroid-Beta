package defpackage;
public final class wq8 implements Runnable {
    public final byte a;
    public final er8 b;

    public wq8(er8 er8Var, boolean z) {
        this.a = (byte) 0;
        this.b = er8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new wq8(er8Var, (byte) 3));
                yd2 yd2Var = er8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = er8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = er8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    er8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                er8Var.b(false);
                return;
            case 2:
                er8Var.b(false);
                return;
            default:
                er8Var.c();
                return;
        }
    }

    public wq8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }
}
