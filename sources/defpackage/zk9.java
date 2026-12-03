package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class zk9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        float f;
        al9 al9Var = (al9) view;
        jl0 jl0Var = (jl0) becVar.H;
        gn9 gn9Var = (gn9) becVar.I;
        ml9 ml9Var = al9Var.d;
        boolean z3 = false;
        if (al9Var.f != jl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        al9Var.f = jl0Var;
        al9Var.h = gn9Var;
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = al9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = vr9.r(pageblockdetails.title, null, true);
            if (!jl0Var.s) {
                jl0Var.s = true;
                if (r.length() == 0 || (vr9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                jl0Var.r = z3;
            }
            ml9Var.setAutoBold(jl0Var.r);
            if (!z2 && String.valueOf(ml9Var.getText()).equals(vr9.l(pageblockdetails.title))) {
                return;
            }
            ml9Var.setTextSilently(r);
            ml9Var.f();
        }
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new al9(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
