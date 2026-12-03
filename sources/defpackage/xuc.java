package defpackage;

import android.view.View;
public final class xuc implements tu3 {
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
                fm1 fm1Var = dvcVar.a;
                fm1Var.invalidate();
                if (fm1Var.getParent() instanceof View) {
                    ((View) fm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dvcVar.a0 = f;
                fm1 fm1Var2 = dvcVar.a;
                fm1Var2.invalidate();
                if (fm1Var2.getParent() instanceof View) {
                    ((View) fm1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
