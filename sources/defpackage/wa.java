package defpackage;

import android.view.View;
import java.io.Serializable;
public final class wa implements td, kkc {
    public final hb a;

    public wa(hb hbVar) {
        this.a = hbVar;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nt ntVar;
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = yfcVar.I(za.class);
        hb hbVar = this.a;
        if (I) {
            String charSequence = yfcVar.m.toString();
            yt ytVar = hbVar.M;
            if (ytVar != null) {
                ytVar.a(charSequence);
            }
        } else if (yfcVar.I(db.class) && (ntVar = hbVar.O) != null) {
            try {
                ntVar.a(hb.a((k97) yfcVar.I));
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        hb hbVar = this.a;
        hbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        hbVar.x.h3.O(true);
    }
}
