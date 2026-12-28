package defpackage;

import android.content.Context;
import android.view.View;
public final class xa1 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        String lowerCase;
        ya1 ya1Var = (ya1) view;
        tub tubVar = (tub) d3fVar.H;
        View.OnClickListener onClickListener = d3fVar.E;
        ya1Var.c = tubVar;
        l49 l49Var = ya1Var.b;
        l49Var.setTag(Long.valueOf(tubVar.id));
        if (pe2.T(tubVar) && !tubVar.megagroup) {
            if (!pe2.t0(tubVar)) {
                lowerCase = ki6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = ki6.M0(2131752247, null).toLowerCase();
            }
        } else if (tubVar.has_geo) {
            lowerCase = ki6.M0(2131748281, null);
        } else if (!pe2.t0(tubVar)) {
            lowerCase = ki6.M0(2131748280, null).toLowerCase();
        } else {
            lowerCase = ki6.M0(2131748277, null).toLowerCase();
        }
        ya1Var.a.w(tubVar, null, null, lowerCase, false, false);
        l49Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ya1(context);
    }
}
