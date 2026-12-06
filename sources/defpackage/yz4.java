package defpackage;
public final class yz4 implements Runnable {
    public final byte a;
    public final f05 b;

    public yz4(f05 f05Var, byte b) {
        this.a = b;
        this.b = f05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.b;
        switch (b) {
            case 0:
                ibd ibdVar = f05Var.m1;
                tb2 tb2Var = f05Var.l1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                d05 d05Var = f05Var.x1;
                if (d05Var != null) {
                    d05Var.setTranslationY(-ibdVar.d());
                }
                ao aoVar = f05Var.r1;
                if (aoVar != null) {
                    aoVar.setTranslationY(-ibdVar.d());
                }
                f05Var.y0();
                return;
            case 1:
                f05Var.x1.performClick();
                return;
            case 2:
                f05Var.n1.o1();
                return;
            default:
                f05Var.dismiss();
                return;
        }
    }
}
