package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yi5 implements dkc, ekc {
    public final zi5 a;

    public yi5(zi5 zi5Var) {
        this.a = zi5Var;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        int i = rfcVar.d;
        boolean z = false;
        if (i != 0) {
            zi5 zi5Var = this.a;
            String str = (String) zi5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zi5Var.b, zi5Var.getContext());
            String M0 = ag6.M0(2131752011, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(ag6.M0(2131752012, null), new y54(zi5Var, str, (byte) 8));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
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
        int i = ((rfc) obj).d;
        zi5 zi5Var = this.a;
        if (i == 0) {
            gj5 a = gj5.a(zi5Var.a);
            a.f.clear();
            a.d();
            zi5Var.f.O(true);
            return;
        }
        fkc fkcVar = zi5Var.h;
        if (fkcVar != null) {
            fkcVar.a((String) zi5Var.c.get(i - 1));
        }
    }
}
