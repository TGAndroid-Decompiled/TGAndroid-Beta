package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class zh9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        float f;
        ai9 ai9Var = (ai9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        gk9 gk9Var = (gk9) tacVar.I;
        mi9 mi9Var = ai9Var.d;
        boolean z3 = false;
        if (ai9Var.f != mk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ai9Var.f = mk0Var;
        ai9Var.h = gk9Var;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = ai9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = uo9.r(pageblockdetails.title, null, true);
            if (!mk0Var.s) {
                mk0Var.s = true;
                if (r.length() == 0 || (uo9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                mk0Var.r = z3;
            }
            mi9Var.setAutoBold(mk0Var.r);
            if (!z2 && String.valueOf(mi9Var.getText()).equals(uo9.l(pageblockdetails.title))) {
                return;
            }
            mi9Var.setTextSilently(r);
            mi9Var.f();
        }
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ai9(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
