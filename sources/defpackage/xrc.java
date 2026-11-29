package defpackage;

import android.view.View;
public final class xrc implements zt3 {
    public final byte a;
    public final dsc b;

    public xrc(dsc dscVar, byte b) {
        this.a = b;
        this.b = dscVar;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        dsc dscVar = this.b;
        switch (b) {
            case 0:
                dscVar.C = f;
                dscVar.a.invalidate();
                return;
            case 1:
                dscVar.c0 = f;
                dm1 dm1Var = dscVar.a;
                dm1Var.invalidate();
                if (dm1Var.getParent() instanceof View) {
                    ((View) dm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dscVar.a0 = f;
                dm1 dm1Var2 = dscVar.a;
                dm1Var2.invalidate();
                if (dm1Var2.getParent() instanceof View) {
                    ((View) dm1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
