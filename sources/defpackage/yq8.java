package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yq8 implements ud, vkc {
    public final byte a;
    public final zq8 b;

    public yq8(zq8 zq8Var, byte b) {
        this.a = b;
        this.b = zq8Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((ggc) obj).d == 1) {
            ftb ftbVar = (ftb) view;
            boolean z = !ftbVar.e.h;
            zq8 zq8Var = this.b;
            zq8Var.n = z;
            ftbVar.setChecked(z);
            zq8Var.d.h3.O(true);
            zq8Var.a0(true);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        zq8 zq8Var = this.b;
        switch (b) {
            case 0:
                zq8Var.e0();
                return;
            default:
                zq8Var.finishFragment();
                return;
        }
    }
}
