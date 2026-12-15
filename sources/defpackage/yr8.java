package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yr8 implements vd, omc {
    public final byte a;
    public final zr8 b;

    public yr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((zhc) obj).d == 1) {
            tub tubVar = (tub) view;
            boolean z = !tubVar.e.h;
            zr8 zr8Var = this.b;
            zr8Var.n = z;
            tubVar.setChecked(z);
            zr8Var.d.h3.O(true);
            zr8Var.a0(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                zr8Var.e0();
                return;
            default:
                zr8Var.finishFragment();
                return;
        }
    }
}
