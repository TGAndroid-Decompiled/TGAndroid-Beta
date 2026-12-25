package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xk2 implements we, axc {
    public final byte a;
    public final bl2 b;

    public xk2(bl2 bl2Var, byte b) {
        this.a = b;
        this.b = bl2Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.l0((yrc) obj, (View) obj2);
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        bl2 bl2Var = this.b;
        switch (b) {
            case 0:
                bl2Var.m0();
                return;
            case 1:
                bl2Var.finishFragment();
                return;
            default:
                bl2Var.m0();
                return;
        }
    }
}
