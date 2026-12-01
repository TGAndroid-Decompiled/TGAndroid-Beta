package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yn8 implements ed, thc {
    public final byte a;
    public final zn8 b;

    public yn8(zn8 zn8Var, byte b) {
        this.a = b;
        this.b = zn8Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((hdc) obj).d == 1) {
            bqb bqbVar = (bqb) view;
            boolean z = !bqbVar.e.h;
            zn8 zn8Var = this.b;
            zn8Var.n = z;
            bqbVar.setChecked(z);
            zn8Var.d.g3.O(true);
            zn8Var.Z(true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        zn8 zn8Var = this.b;
        switch (b) {
            case 0:
                zn8Var.d0();
                return;
            default:
                zn8Var.finishFragment();
                return;
        }
    }
}
