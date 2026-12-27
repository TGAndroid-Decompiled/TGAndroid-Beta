package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements ve, ohe {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uu uuVar;
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = lceVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = lceVar.m.toString();
            vo7 vo7Var = ibVar.P;
            if (vo7Var != null) {
                vo7Var.a(charSequence);
            }
        } else if (lceVar.J(eb.class) && (uuVar = ibVar.R) != null) {
            try {
                uuVar.a(ib.a((vh7) lceVar.I));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
