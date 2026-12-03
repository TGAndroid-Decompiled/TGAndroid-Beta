package defpackage;

import android.view.View;
public final class wuc implements su3 {
    public final byte a;
    public final cvc b;

    public wuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                cvcVar.C = f;
                cvcVar.a.invalidate();
                return;
            case 1:
                cvcVar.c0 = f;
                em1 em1Var = cvcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                cvcVar.a0 = f;
                em1 em1Var2 = cvcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
