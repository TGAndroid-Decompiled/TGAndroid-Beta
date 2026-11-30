package defpackage;

import android.view.View;
import java.io.Serializable;
public final class x81 implements efc, ffc, it7 {
    public final k91 a;

    public x81(k91 k91Var) {
        this.a = k91Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        return this.a.onInsetsInternal(view, i5dVar);
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = tacVar.H;
        if (obj instanceof h91) {
            this.a.Y(((h91) obj).c, (g91) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((tac) obj, (View) obj2);
    }
}
