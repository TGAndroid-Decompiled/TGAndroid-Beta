package defpackage;

import android.os.Build;
public final class wva implements g15, h15 {
    public final ewa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        ewa ewaVar = this.a;
        bs3 bs3Var = ewaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
            if (azd.a(i, 4)) {
                bs3Var.h(ewaVar.V0.e());
            }
            bs3Var.e(ewaVar.n2, ewaVar.b.getWidth(), ewaVar.b.getHeight());
        }
    }
}
