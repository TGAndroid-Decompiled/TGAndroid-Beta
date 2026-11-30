package defpackage;

import android.view.View;
import java.io.Serializable;
public final class x81 implements lgc, mgc, qu7 {
    public final k91 a;

    public x81(k91 k91Var) {
        this.a = k91Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        return this.a.onInsetsInternal(view, a7dVar);
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = accVar.H;
        if (obj instanceof h91) {
            this.a.Z(((h91) obj).c, (g91) view);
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
        this.a.i0((acc) obj, (View) obj2);
    }
}
