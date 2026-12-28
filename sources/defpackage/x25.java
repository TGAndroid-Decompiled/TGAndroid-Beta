package defpackage;
public final class x25 implements Runnable {
    public final byte a;
    public final f35 b;

    public x25(f35 f35Var, byte b) {
        this.a = b;
        this.b = f35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f35 f35Var = this.b;
        switch (b) {
            case 0:
                o0g o0gVar = f35Var.q1;
                tb2 tb2Var = f35Var.p1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                d35 d35Var = f35Var.B1;
                if (d35Var != null) {
                    d35Var.setTranslationY(-o0gVar.d());
                }
                vo voVar = f35Var.v1;
                if (voVar != null) {
                    voVar.setTranslationY(-o0gVar.d());
                }
                f35Var.z0();
                return;
            case 1:
                f35Var.B1.performClick();
                return;
            case 2:
                f35Var.r1.v1();
                return;
            default:
                f35Var.dismiss();
                return;
        }
    }
}
