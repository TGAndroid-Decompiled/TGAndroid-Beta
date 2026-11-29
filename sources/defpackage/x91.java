package defpackage;

import android.view.View;
import java.io.Serializable;
public final class x91 implements pfc, qfc, st7 {
    public final ka1 a;

    public x91(ka1 ka1Var) {
        this.a = ka1Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        return this.a.onInsetsInternal(view, t5dVar);
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = ebcVar.H;
        if (obj instanceof ha1) {
            this.a.a0(((ha1) obj).c, (ga1) view);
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
        this.a.j0((ebc) obj, (View) obj2);
    }
}
