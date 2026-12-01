package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class wh9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        xh9 xh9Var = (xh9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) fdcVar.H;
        int i = fdcVar.A;
        String str = (String) fdcVar.m;
        boolean z2 = fdcVar.e;
        ysb ysbVar = xh9Var.P;
        u69 u69Var = xh9Var.c;
        vh9 vh9Var = xh9Var.b0;
        if (vh9Var == null || xh9Var.a0 != stargiftattributepattern.document.id) {
            xh9Var.a0 = stargiftattributepattern.document.id;
            if (vh9Var != null) {
                vh9Var.o(u69Var);
            }
            ?? vlVar = new vl(3, xh9Var.W, stargiftattributepattern.document);
            xh9Var.b0 = vlVar;
            aub.x(xh9Var, vlVar, ctb.E8, ysbVar, PorterDuff.Mode.SRC_IN);
        }
        if (u69Var.isAttachedToWindow()) {
            xh9Var.b0.b(u69Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, ysbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new cdc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        xh9Var.j(spannableStringBuilder, 0, xh9Var.b0);
        xh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new xh9(i, ysbVar, context);
    }
}
