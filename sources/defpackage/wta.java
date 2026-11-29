package defpackage;

import android.content.Context;
import android.view.View;
public final class wta extends ncc {
    public final bua Q;

    public wta(bua buaVar, u99 u99Var, Context context, int i, tl8 tl8Var, wqb wqbVar) {
        super(u99Var, context, i, 0, true, tl8Var, wqbVar);
        this.Q = buaVar;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        super.t(xa9Var, i);
        View view = xa9Var.a;
        if (!(view instanceof zta)) {
            return;
        }
        zta ztaVar = (zta) view;
        xta xtaVar = ztaVar.w;
        boolean b1 = this.Q.b1(xtaVar);
        ztaVar.c.f(b1, false);
        ztaVar.r.a(b1, false);
        ztaVar.setOnClickListener(new y09(this, xtaVar, (byte) 15));
    }
}
