package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements vd, elc {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tt ttVar;
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = sgcVar.I(ab.class);
        ib ibVar = this.a;
        if (I) {
            String charSequence = sgcVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
            }
        } else if (sgcVar.I(eb.class) && (ttVar = ibVar.O) != null) {
            try {
                ttVar.a(ib.a((pa7) sgcVar.I));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final void m(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
