package defpackage;

import android.content.Context;
import android.view.View;
public final class zva extends oec {
    public final ewa Q;

    public zva(ewa ewaVar, tb9 tb9Var, Context context, int i, bn8 bn8Var, ysb ysbVar) {
        super(tb9Var, context, i, 0, true, bn8Var, ysbVar);
        this.Q = ewaVar;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        super.t(yc9Var, i);
        View view = yc9Var.a;
        if (!(view instanceof cwa)) {
            return;
        }
        cwa cwaVar = (cwa) view;
        awa awaVar = cwaVar.w;
        boolean V0 = this.Q.V0(awaVar);
        cwaVar.c.f(V0, false);
        cwaVar.r.a(V0, false);
        cwaVar.setOnClickListener(new e29(this, awaVar, (byte) 17));
    }
}
