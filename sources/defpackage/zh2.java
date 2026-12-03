package defpackage;

import android.view.View;
import java.io.Serializable;
public final class zh2 implements nd, oic {
    public final byte a;
    public final ci2 b;

    public zh2(ci2 ci2Var, byte b) {
        this.a = b;
        this.b = ci2Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.e0((cec) obj, (View) obj2);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ci2 ci2Var = this.b;
        switch (b) {
            case 0:
                ci2Var.f0();
                return;
            case 1:
                ci2Var.finishFragment();
                return;
            default:
                ci2Var.f0();
                return;
        }
    }
}
