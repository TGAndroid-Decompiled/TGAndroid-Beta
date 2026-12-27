package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class vw9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        float f;
        ww9 ww9Var = (ww9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        dz9 dz9Var = (dz9) lceVar.I;
        ix9 ix9Var = ww9Var.d;
        boolean z3 = false;
        if (ww9Var.f != jn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ww9Var.f = jn0Var;
        ww9Var.h = dz9Var;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = ww9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = r3a.r(pageblockdetails.title, null, true);
            if (!jn0Var.s) {
                jn0Var.s = true;
                if (r.length() == 0 || (r3a.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                jn0Var.r = z3;
            }
            ix9Var.setAutoBold(jn0Var.r);
            if (!z2 && String.valueOf(ix9Var.getText()).equals(r3a.l(pageblockdetails.title))) {
                return;
            }
            ix9Var.setTextSilently(r);
            ix9Var.f();
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ww9(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
