package defpackage;

import android.content.Context;
import android.view.View;
public final class wva extends lec {
    public final bwa Q;

    public wva(bwa bwaVar, qb9 qb9Var, Context context, int i, ym8 ym8Var, vsb vsbVar) {
        super(qb9Var, context, i, 0, true, ym8Var, vsbVar);
        this.Q = bwaVar;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        super.t(vc9Var, i);
        View view = vc9Var.a;
        if (!(view instanceof zva)) {
            return;
        }
        zva zvaVar = (zva) view;
        xva xvaVar = zvaVar.w;
        boolean V0 = this.Q.V0(xvaVar);
        zvaVar.c.f(V0, false);
        zvaVar.r.a(V0, false);
        zvaVar.setOnClickListener(new b29(this, xvaVar, (byte) 17));
    }
}
