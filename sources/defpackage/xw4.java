package defpackage;
public final class xw4 implements Runnable {
    public final byte a;
    public final ex4 b;

    public xw4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                s5d s5dVar = ex4Var.q1;
                ga2 ga2Var = ex4Var.p1;
                if (ga2Var != null) {
                    ga2Var.d();
                }
                cx4 cx4Var = ex4Var.B1;
                if (cx4Var != null) {
                    cx4Var.setTranslationY(-s5dVar.d());
                }
                hn hnVar = ex4Var.v1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-s5dVar.d());
                }
                ex4Var.E0();
                return;
            case 1:
                ex4Var.B1.performClick();
                return;
            case 2:
                ex4Var.r1.p1();
                return;
            default:
                ex4Var.dismiss();
                return;
        }
    }
}
