package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zp5 implements wvc, xvc {
    public final aq5 a;

    public zp5(aq5 aq5Var) {
        this.a = aq5Var;
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        int i = zqcVar.d;
        boolean z = false;
        if (i != 0) {
            aq5 aq5Var = this.a;
            String str = (String) aq5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aq5Var.b, aq5Var.getContext());
            String M0 = on6.M0(2131752013, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(on6.M0(2131752014, null), new p34(aq5Var, str, (byte) 10));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((zqc) obj).d;
        aq5 aq5Var = this.a;
        if (i == 0) {
            hq5 a = hq5.a(aq5Var.a);
            a.f.clear();
            a.d();
            aq5Var.f.O(true);
            return;
        }
        yvc yvcVar = aq5Var.h;
        if (yvcVar != null) {
            yvcVar.a((String) aq5Var.c.get(i - 1));
        }
    }
}
