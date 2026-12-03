package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class yh9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        zh9 zh9Var = (zh9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        zh9Var.getClass();
        ShapeDrawable K = wtb.K(ol.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ol.v1(spannableStringBuilder, str, zh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ydc(ol.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        zh9Var.j(spannableStringBuilder, 0, K);
        zh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        a8 a8Var = new a8(0, rtbVar, context, false, false);
        a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        a8Var.c(wtb.E8, wtb.F8);
        a8Var.g(-1, PorterDuff.Mode.MULTIPLY);
        a8Var.c.setTranslationX(ol.M(2.0f));
        a8Var.a(2);
        a8Var.setBackground(null);
        return a8Var;
    }
}
