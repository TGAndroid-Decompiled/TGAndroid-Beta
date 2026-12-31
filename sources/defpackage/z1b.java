package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
public final class z1b extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    public static aff i(int i, int i2, jyc jycVar) {
        String e;
        aff M = aff.M(z1b.class);
        M.d = i;
        M.A = i2;
        long j = jycVar.stars;
        M.C = j;
        M.m = rf6.H(' ', "StarsCount", (int) j);
        if (jycVar.loadingStorePrice) {
            e = null;
        } else {
            e = wj0.h().e(jycVar.amount, jycVar.currency);
        }
        M.n = e;
        M.H = jycVar;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        float f;
        a2b a2bVar = (a2b) view;
        int i = affVar.A;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        xo xoVar = a2bVar.e;
        TextView textView = a2bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        a2bVar.n = i;
        if (!equals) {
            a2bVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (a2bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                a2bVar.f = spannableString;
                spannableString.setSpan(new je6(pm.M(55.0f), xoVar), 0, a2bVar.f.length(), 33);
            }
            charSequence2 = a2bVar.f;
        }
        xoVar.setText(charSequence2);
        if (rf6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pm.M(2.66f)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pm.M(2.66f));
        }
        a2bVar.h = z;
        a2bVar.invalidate();
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.A == affVar2.A && affVar.d == affVar2.d && TextUtils.equals(affVar.n, affVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new a2b(context, wueVar);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }
}
