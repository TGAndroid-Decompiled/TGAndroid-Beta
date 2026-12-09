package defpackage;

import android.view.View;
import java.io.Serializable;
public final class z89 implements elc, flc {
    public final e99 a;

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((sgc) obj, (View) obj2);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (sgcVar.a == 16) {
            Object obj = sgcVar.H;
            if (!(obj instanceof h99) || !((h99) obj).g) {
                this.a.i0(sgcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
