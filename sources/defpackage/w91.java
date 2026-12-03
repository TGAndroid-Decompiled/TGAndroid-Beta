package defpackage;

import android.view.View;
import java.io.Serializable;
public final class w91 implements oic, pic, lw7 {
    public final ja1 a;

    public w91(ja1 ja1Var) {
        this.a = ja1Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = cecVar.H;
        if (obj instanceof ga1) {
            this.a.a0(((ga1) obj).c, (fa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((cec) obj, (View) obj2);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.onInsetsInternal(view, d9dVar);
    }
}
