package defpackage;
public final class y65 implements Runnable {
    public final byte a;
    public final g75 b;

    public y65(g75 g75Var, byte b) {
        this.a = b;
        this.b = g75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g75 g75Var = this.b;
        switch (b) {
            case 0:
                eaf eafVar = g75Var.q1;
                wd2 wd2Var = g75Var.p1;
                if (wd2Var != null) {
                    wd2Var.d();
                }
                e75 e75Var = g75Var.B1;
                if (e75Var != null) {
                    e75Var.setTranslationY(-eafVar.d());
                }
                ip ipVar = g75Var.v1;
                if (ipVar != null) {
                    ipVar.setTranslationY(-eafVar.d());
                }
                g75Var.z0();
                return;
            case 1:
                g75Var.B1.performClick();
                return;
            case 2:
                g75Var.r1.v1();
                return;
            default:
                g75Var.dismiss();
                return;
        }
    }
}
