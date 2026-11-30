package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class xda implements efc, ffc, it7 {
    public final gea a;

    public xda(gea geaVar) {
        this.a = geaVar;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        int i = I0.d;
        gea geaVar = this.a;
        geaVar.d0 = i;
        int i2 = I0.b;
        if (geaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = geaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                geaVar.Q.setLayoutParams(layoutParams);
            }
        }
        eg0.g(geaVar.c, i2, i, gl.M(12.0f), geaVar.e0);
        return i5d.b;
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.h0(tacVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((tac) obj);
    }
}
