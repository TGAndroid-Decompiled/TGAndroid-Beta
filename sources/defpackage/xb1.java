package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xb1 implements axc, bxc, a78 {
    public final kc1 a;

    public xb1(kc1 kc1Var) {
        this.a = kc1Var;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = yrcVar.H;
        if (obj instanceof hc1) {
            this.a.h0(((hc1) obj).c, (gc1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.q0((yrc) obj, (View) obj2);
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        return this.a.onInsetsInternal(view, ipdVar);
    }
}
