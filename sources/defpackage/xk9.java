package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class xk9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yk9 yk9Var = (yk9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        iwb iwbVar = yk9Var.P;
        la9 la9Var = yk9Var.c;
        wk9 wk9Var = yk9Var.d0;
        if (wk9Var == null || yk9Var.c0 != stargiftattributepattern.document.id) {
            yk9Var.c0 = stargiftattributepattern.document.id;
            if (wk9Var != null) {
                wk9Var.o(la9Var);
            }
            ?? qmVar = new qm(3, yk9Var.b0, stargiftattributepattern.document);
            yk9Var.d0 = qmVar;
            lxb.x(yk9Var, qmVar, nwb.E8, iwbVar, PorterDuff.Mode.SRC_IN);
        }
        if (la9Var.isAttachedToWindow()) {
            yk9Var.d0.b(la9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, iwbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new pgc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        yk9Var.k(spannableStringBuilder, 0, yk9Var.d0);
        yk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new yk9(i, iwbVar, context);
    }
}
