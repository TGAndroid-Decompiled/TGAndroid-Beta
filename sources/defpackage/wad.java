package defpackage;

import android.view.View;
public final class wad implements kz3 {
    public final byte a;
    public final cbd b;

    public wad(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                cbdVar.C = f;
                cbdVar.a.invalidate();
                return;
            case 1:
                cbdVar.c0 = f;
                qk2 qk2Var = cbdVar.a;
                qk2Var.invalidate();
                if (qk2Var.getParent() instanceof View) {
                    ((View) qk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                cbdVar.a0 = f;
                qk2 qk2Var2 = cbdVar.a;
                qk2Var2.invalidate();
                if (qk2Var2.getParent() instanceof View) {
                    ((View) qk2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
