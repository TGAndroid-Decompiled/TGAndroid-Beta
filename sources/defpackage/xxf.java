package defpackage;

import android.view.View;
public final class xxf implements qu3 {
    public final byte a;
    public final dyf b;

    public xxf(dyf dyfVar, byte b) {
        this.a = b;
        this.b = dyfVar;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        dyf dyfVar = this.b;
        switch (b) {
            case 0:
                dyfVar.C = f;
                dyfVar.a.invalidate();
                return;
            case 1:
                dyfVar.c0 = f;
                kg2 kg2Var = dyfVar.a;
                kg2Var.invalidate();
                if (kg2Var.getParent() instanceof View) {
                    ((View) kg2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dyfVar.a0 = f;
                kg2 kg2Var2 = dyfVar.a;
                kg2Var2.invalidate();
                if (kg2Var2.getParent() instanceof View) {
                    ((View) kg2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
