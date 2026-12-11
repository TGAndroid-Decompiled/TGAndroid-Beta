package defpackage;

import android.view.View;
import java.io.Serializable;
public final class wa implements ud, vkc {
    public final hb a;

    public wa(hb hbVar) {
        this.a = hbVar;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tt ttVar;
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = ggcVar.I(za.class);
        hb hbVar = this.a;
        if (I) {
            String charSequence = ggcVar.m.toString();
            qd qdVar = hbVar.M;
            if (qdVar != null) {
                qdVar.a(charSequence);
            }
        } else if (ggcVar.I(db.class) && (ttVar = hbVar.O) != null) {
            try {
                ttVar.a(hb.a((ca7) ggcVar.I));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        hb hbVar = this.a;
        hbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        hbVar.x.h3.O(true);
    }
}
