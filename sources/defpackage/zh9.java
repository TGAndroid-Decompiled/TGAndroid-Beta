package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class zh9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ai9 ai9Var = (ai9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        ai9Var.getClass();
        ShapeDrawable K = wtb.K(pl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, ai9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new zdc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ai9Var.j(spannableStringBuilder, 0, K);
        ai9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        a8 a8Var = new a8(0, stbVar, context, false, false);
        a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        a8Var.c(wtb.E8, wtb.F8);
        a8Var.g(-1, PorterDuff.Mode.MULTIPLY);
        a8Var.c.setTranslationX(pl.M(2.0f));
        a8Var.a(2);
        a8Var.setBackground(null);
        return a8Var;
    }
}
