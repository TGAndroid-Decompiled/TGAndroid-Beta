package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements vd, omc {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = zhcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zhcVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
            }
        } else if (zhcVar.J(eb.class) && (utVar = ibVar.O) != null) {
            try {
                utVar.a(ib.a((xa7) zhcVar.I));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
