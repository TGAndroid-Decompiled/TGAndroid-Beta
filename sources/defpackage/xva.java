package defpackage;

import android.os.Build;
public final class xva implements f15, g15 {
    public final fwa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        fwa fwaVar = this.a;
        as3 as3Var = fwaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (bzd.a(i, 4)) {
                as3Var.h(fwaVar.V0.e());
            }
            as3Var.e(fwaVar.n2, fwaVar.b.getWidth(), fwaVar.b.getHeight());
        }
    }
}
