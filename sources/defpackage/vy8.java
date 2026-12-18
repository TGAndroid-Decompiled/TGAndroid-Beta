package defpackage;

import android.view.View;
import java.io.Serializable;
public final class vy8 implements wd, wvc {
    public final byte a;
    public final wy8 b;

    public vy8(wy8 wy8Var, byte b) {
        this.a = b;
        this.b = wy8Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((zqc) obj).d == 1) {
            f3c f3cVar = (f3c) view;
            boolean z = !f3cVar.e.h;
            wy8 wy8Var = this.b;
            wy8Var.n = z;
            f3cVar.setChecked(z);
            wy8Var.d.k3.O(true);
            wy8Var.g0(true);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        wy8 wy8Var = this.b;
        switch (b) {
            case 0:
                wy8Var.k0();
                return;
            default:
                wy8Var.finishFragment();
                return;
        }
    }
}
