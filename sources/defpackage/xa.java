package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements wd, wvc {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wt wtVar;
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = zqcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zqcVar.m.toString();
            sd sdVar = ibVar.P;
            if (sdVar != null) {
                sdVar.a(charSequence);
            }
        } else if (zqcVar.J(eb.class) && (wtVar = ibVar.R) != null) {
            try {
                wtVar.a(ib.a((ug7) zqcVar.I));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.k3.O(true);
    }
}
