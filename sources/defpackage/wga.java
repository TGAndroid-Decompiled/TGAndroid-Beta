package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class wga implements nic, oic, kw7 {
    public final fha a;

    public wga(fha fhaVar) {
        this.a = fhaVar;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(becVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((bec) obj);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.d;
        fha fhaVar = this.a;
        fhaVar.d0 = i;
        int i2 = I0.b;
        if (fhaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = fhaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                fhaVar.Q.setLayoutParams(layoutParams);
            }
        }
        ch0.i(fhaVar.c, i2, i, ol.M(12.0f), fhaVar.e0);
        return d9d.b;
    }
}
