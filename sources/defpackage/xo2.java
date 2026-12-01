package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xo2 implements thc, uhc, vv7, mi7 {
    public final ap2 a;

    public xo2(ap2 ap2Var) {
        this.a = ap2Var;
    }

    @Override
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(hdcVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((hdc) obj);
    }

    @Override
    public final void i(boolean z) {
        ap2 ap2Var = this.a;
        ap2Var.finishFragment();
        ap2Var.getNotificationCenter().k(or7.J2, Long.valueOf(-ap2Var.c), null, ap2Var.J, Boolean.valueOf(z));
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 f = f8dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return f8d.b;
    }
}
