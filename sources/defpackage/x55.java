package defpackage;
public final class x55 implements Runnable {
    public final byte a;
    public final e65 b;

    public x55(e65 e65Var, byte b) {
        this.a = b;
        this.b = e65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e65 e65Var = this.b;
        switch (b) {
            case 0:
                kod kodVar = e65Var.p1;
                dd2 dd2Var = e65Var.o1;
                if (dd2Var != null) {
                    dd2Var.d();
                }
                c65 c65Var = e65Var.A1;
                if (c65Var != null) {
                    c65Var.setTranslationY(-kodVar.d());
                }
                ko koVar = e65Var.u1;
                if (koVar != null) {
                    koVar.setTranslationY(-kodVar.d());
                }
                e65Var.x0();
                return;
            case 1:
                e65Var.A1.performClick();
                return;
            case 2:
                e65Var.q1.r1();
                return;
            default:
                e65Var.dismiss();
                return;
        }
    }
}
