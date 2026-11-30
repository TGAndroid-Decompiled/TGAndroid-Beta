package defpackage;

import android.view.View;
import java.io.Serializable;
public final class w12 implements lgc, mgc {
    public final c22 a;

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        this.a.P(accVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.P((acc) obj, (View) obj2);
    }
}
