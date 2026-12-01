package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xn8 implements ed, qhc {
    public final byte a;
    public final yn8 b;

    public xn8(yn8 yn8Var, byte b) {
        this.a = b;
        this.b = yn8Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((fdc) obj).d == 1) {
            zpb zpbVar = (zpb) view;
            boolean z = !zpbVar.e.h;
            yn8 yn8Var = this.b;
            yn8Var.n = z;
            zpbVar.setChecked(z);
            yn8Var.d.g3.O(true);
            yn8Var.Y(true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yn8 yn8Var = this.b;
        switch (b) {
            case 0:
                yn8Var.c0();
                return;
            default:
                yn8Var.finishFragment();
                return;
        }
    }
}
