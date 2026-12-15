package defpackage;
public final class w15 implements Runnable {
    public final byte a;
    public final d25 b;

    public w15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                zdd zddVar = d25Var.m1;
                ac2 ac2Var = d25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                b25 b25Var = d25Var.x1;
                if (b25Var != null) {
                    b25Var.setTranslationY(-zddVar.d());
                }
                jo joVar = d25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-zddVar.d());
                }
                d25Var.y0();
                return;
            case 1:
                d25Var.x1.performClick();
                return;
            case 2:
                d25Var.n1.o1();
                return;
            default:
                d25Var.dismiss();
                return;
        }
    }
}
