package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xa implements te, wjf {
    public final ib a;

    public xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hu huVar;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = affVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = affVar.m.toString();
            se7 se7Var = ibVar.P;
            if (se7Var != null) {
                se7Var.a(charSequence);
            }
        } else if (affVar.J(eb.class) && (huVar = ibVar.R) != null) {
            try {
                huVar.a(ib.a((z77) affVar.I));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
