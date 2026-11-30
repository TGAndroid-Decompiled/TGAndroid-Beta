package defpackage;

import android.content.Context;
import android.view.View;
public final class vua extends jdc {
    public final ava Q;

    public vua(ava avaVar, ra9 ra9Var, Context context, int i, wl8 wl8Var, trb trbVar) {
        super(ra9Var, context, i, 0, true, wl8Var, trbVar);
        this.Q = avaVar;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        super.t(ub9Var, i);
        View view = ub9Var.a;
        if (!(view instanceof yua)) {
            return;
        }
        yua yuaVar = (yua) view;
        wua wuaVar = yuaVar.w;
        boolean b1 = this.Q.b1(wuaVar);
        yuaVar.c.f(b1, false);
        yuaVar.r.a(b1, false);
        yuaVar.setOnClickListener(new b19(this, wuaVar, (byte) 16));
    }
}
