package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class xga implements oic, pic, lw7 {
    public final gha a;

    public xga(gha ghaVar) {
        this.a = ghaVar;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(cecVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((cec) obj);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        int i = I0.d;
        gha ghaVar = this.a;
        ghaVar.d0 = i;
        int i2 = I0.b;
        if (ghaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ghaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ghaVar.Q.setLayoutParams(layoutParams);
            }
        }
        dh0.i(ghaVar.c, i2, i, pl.M(12.0f), ghaVar.e0);
        return d9d.b;
    }
}
