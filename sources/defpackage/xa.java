package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements we, axc {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wu wuVar;
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = yrcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = yrcVar.m.toString();
            se seVar = ibVar.P;
            if (seVar != null) {
                seVar.a(charSequence);
            }
        } else if (yrcVar.J(eb.class) && (wuVar = ibVar.R) != null) {
            try {
                wuVar.a(ib.a((qh7) yrcVar.I));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
