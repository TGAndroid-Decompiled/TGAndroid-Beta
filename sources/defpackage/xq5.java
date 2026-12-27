package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xq5 implements ohe, phe {
    public final yq5 a;

    public xq5(yq5 yq5Var) {
        this.a = yq5Var;
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        int i = lceVar.d;
        boolean z = false;
        if (i != 0) {
            yq5 yq5Var = this.a;
            String str = (String) yq5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yq5Var.b, yq5Var.getContext());
            String M0 = qo6.M0(2131751977, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(qo6.M0(2131751978, null), new j04(yq5Var, str, (byte) 11));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((lce) obj).d;
        yq5 yq5Var = this.a;
        if (i == 0) {
            fr5 a = fr5.a(yq5Var.a);
            a.f.clear();
            a.d();
            yq5Var.f.O(true);
            return;
        }
        qhe qheVar = yq5Var.h;
        if (qheVar != null) {
            qheVar.a((String) yq5Var.c.get(i - 1));
        }
    }
}
