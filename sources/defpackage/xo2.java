package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xo2 implements qhc, rhc, uv7, ni7 {
    public final ap2 a;

    public xo2(ap2 ap2Var) {
        this.a = ap2Var;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(fdcVar, view));
    }

    @Override
    public final void i(boolean z) {
        ap2 ap2Var = this.a;
        ap2Var.finishFragment();
        ap2Var.getNotificationCenter().k(nr7.J2, Long.valueOf(-ap2Var.c), null, ap2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((fdc) obj);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 f = e8dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return e8d.b;
    }
}
