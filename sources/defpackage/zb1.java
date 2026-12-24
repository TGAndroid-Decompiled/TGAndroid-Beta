package defpackage;

import android.view.View;
import java.io.Serializable;
public final class zb1 implements iyc, jyc, x78 {
    public final mc1 a;

    public zb1(mc1 mc1Var) {
        this.a = mc1Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        return this.a.onInsetsInternal(view, rqdVar);
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = htcVar.H;
        if (obj instanceof jc1) {
            this.a.h0(((jc1) obj).c, (ic1) view);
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
        this.a.q0((htc) obj, (View) obj2);
    }
}
