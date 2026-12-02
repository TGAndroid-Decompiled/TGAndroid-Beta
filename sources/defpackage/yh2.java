package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yh2 implements md, oic {
    public final byte a;
    public final bi2 b;

    public yh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.e0((cec) obj, (View) obj2);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.f0();
                return;
            case 1:
                bi2Var.finishFragment();
                return;
            default:
                bi2Var.f0();
                return;
        }
    }
}
