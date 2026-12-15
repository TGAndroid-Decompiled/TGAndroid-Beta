package defpackage;

import android.view.View;
public final class xyc implements ov3 {
    public final byte a;
    public final dzc b;

    public xyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                dzcVar.C = f;
                dzcVar.a.invalidate();
                return;
            case 1:
                dzcVar.c0 = f;
                li2 li2Var = dzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dzcVar.a0 = f;
                li2 li2Var2 = dzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
