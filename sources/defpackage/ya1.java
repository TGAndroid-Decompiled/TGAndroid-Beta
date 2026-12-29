package defpackage;

import android.content.Context;
import android.view.View;
public final class ya1 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        String lowerCase;
        za1 za1Var = (za1) view;
        bxb bxbVar = (bxb) v6fVar.H;
        View.OnClickListener onClickListener = v6fVar.E;
        za1Var.c = bxbVar;
        d69 d69Var = za1Var.b;
        d69Var.setTag(Long.valueOf(bxbVar.id));
        if (qe2.T(bxbVar) && !bxbVar.megagroup) {
            if (!qe2.t0(bxbVar)) {
                lowerCase = fj6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = fj6.M0(2131752247, null).toLowerCase();
            }
        } else if (bxbVar.has_geo) {
            lowerCase = fj6.M0(2131748248, null);
        } else if (!qe2.t0(bxbVar)) {
            lowerCase = fj6.M0(2131748247, null).toLowerCase();
        } else {
            lowerCase = fj6.M0(2131748244, null).toLowerCase();
        }
        za1Var.a.w(bxbVar, null, null, lowerCase, false, false);
        d69Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new za1(context);
    }
}
