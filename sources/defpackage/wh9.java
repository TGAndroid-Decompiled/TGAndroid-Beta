package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class wh9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        xh9 xh9Var = (xh9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) hdcVar.H;
        int i = hdcVar.A;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        atb atbVar = xh9Var.P;
        w69 w69Var = xh9Var.c;
        vh9 vh9Var = xh9Var.b0;
        if (vh9Var == null || xh9Var.a0 != stargiftattributepattern.document.id) {
            xh9Var.a0 = stargiftattributepattern.document.id;
            if (vh9Var != null) {
                vh9Var.o(w69Var);
            }
            ?? vlVar = new vl(3, xh9Var.W, stargiftattributepattern.document);
            xh9Var.b0 = vlVar;
            cub.x(xh9Var, vlVar, etb.E8, atbVar, PorterDuff.Mode.SRC_IN);
        }
        if (w69Var.isAttachedToWindow()) {
            xh9Var.b0.b(w69Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, atbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new edc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        xh9Var.j(spannableStringBuilder, 0, xh9Var.b0);
        xh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xh9(i, atbVar, context);
    }
}
