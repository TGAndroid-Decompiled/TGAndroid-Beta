package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xg5 implements lgc, mgc {
    public final yg5 a;

    public xg5(yg5 yg5Var) {
        this.a = yg5Var;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        int i = accVar.d;
        boolean z = false;
        if (i != 0) {
            yg5 yg5Var = this.a;
            String str = (String) yg5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yg5Var.b, yg5Var.getContext());
            String M0 = xd6.M0(2131752011, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(xd6.M0(2131752012, null), new g44(yg5Var, str, (byte) 8));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((acc) obj).d;
        yg5 yg5Var = this.a;
        if (i == 0) {
            fh5 a = fh5.a(yg5Var.a);
            a.f.clear();
            a.d();
            yg5Var.f.O(true);
            return;
        }
        ngc ngcVar = yg5Var.h;
        if (ngcVar != null) {
            ngcVar.a((String) yg5Var.c.get(i - 1));
        }
    }
}
