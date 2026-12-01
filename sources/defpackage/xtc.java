package defpackage;

import android.view.View;
public final class xtc implements yt3 {
    public final byte a;
    public final duc b;

    public xtc(duc ducVar, byte b) {
        this.a = b;
        this.b = ducVar;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
        byte b = this.a;
        duc ducVar = this.b;
        switch (b) {
            case 0:
                ducVar.C = f;
                ducVar.a.invalidate();
                return;
            case 1:
                ducVar.c0 = f;
                rl1 rl1Var = ducVar.a;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                ducVar.a0 = f;
                rl1 rl1Var2 = ducVar.a;
                rl1Var2.invalidate();
                if (rl1Var2.getParent() instanceof View) {
                    ((View) rl1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
