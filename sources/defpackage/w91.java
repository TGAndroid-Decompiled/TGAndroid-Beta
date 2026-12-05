package defpackage;

import android.view.View;
import java.io.Serializable;
public final class w91 implements dkc, ekc, ux7 {
    public final ja1 a;

    public w91(ja1 ja1Var) {
        this.a = ja1Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        return this.a.onInsetsInternal(view, tadVar);
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = rfcVar.H;
        if (obj instanceof ga1) {
            this.a.a0(((ga1) obj).c, (fa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((rfc) obj, (View) obj2);
    }
}
