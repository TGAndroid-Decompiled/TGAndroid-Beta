package defpackage;

import android.view.View;
public final class xuc implements su3 {
    public final byte a;
    public final dvc b;

    public xuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                dvcVar.C = f;
                dvcVar.a.invalidate();
                return;
            case 1:
                dvcVar.c0 = f;
                em1 em1Var = dvcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dvcVar.a0 = f;
                em1 em1Var2 = dvcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
