package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class xl9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        yl9 yl9Var = (yl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) kicVar.H;
        int i = kicVar.A;
        String str = (String) kicVar.m;
        boolean z2 = kicVar.e;
        cyb cybVar = yl9Var.P;
        jb9 jb9Var = yl9Var.c;
        wl9 wl9Var = yl9Var.d0;
        if (wl9Var == null || yl9Var.c0 != stargiftattributepattern.document.id) {
            yl9Var.c0 = stargiftattributepattern.document.id;
            if (wl9Var != null) {
                wl9Var.o(jb9Var);
            }
            ?? qmVar = new qm(3, yl9Var.b0, stargiftattributepattern.document);
            yl9Var.d0 = qmVar;
            izb.x(yl9Var, qmVar, gyb.y8, cybVar, PorterDuff.Mode.SRC_IN);
        }
        if (jb9Var.isAttachedToWindow()) {
            yl9Var.d0.b(jb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, cybVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new hic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        yl9Var.k(spannableStringBuilder, 0, yl9Var.d0);
        yl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new yl9(i, cybVar, context);
    }
}
