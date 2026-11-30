package defpackage;

import android.view.View;
import java.io.Serializable;
public final class w12 implements efc, ffc {
    public final c22 a;

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        this.a.P(tacVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.P((tac) obj, (View) obj2);
    }
}
