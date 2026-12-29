package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
public final class x8b extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, int i2, mtc mtcVar) {
        String e;
        v6f M = v6f.M(x8b.class);
        M.d = i;
        M.A = i2;
        long j = mtcVar.stars;
        M.C = j;
        M.m = fj6.H(' ', "StarsCount", (int) j);
        if (mtcVar.loadingStorePrice) {
            e = null;
        } else {
            e = ck0.h().e(mtcVar.amount, mtcVar.currency);
        }
        M.n = e;
        M.H = mtcVar;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        float f;
        y8b y8bVar = (y8b) view;
        int i = v6fVar.A;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        vo voVar = y8bVar.e;
        TextView textView = y8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        y8bVar.n = i;
        if (!equals) {
            y8bVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (y8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                y8bVar.f = spannableString;
                spannableString.setSpan(new xh6(nm.M(55.0f), voVar), 0, y8bVar.f.length(), 33);
            }
            charSequence2 = y8bVar.f;
        }
        voVar.setText(charSequence2);
        if (fj6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * nm.M(2.66f)).setDuration(320L).setInterpolator(i63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * nm.M(2.66f));
        }
        y8bVar.h = z;
        y8bVar.invalidate();
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.A == v6fVar2.A && v6fVar.d == v6fVar2.d && TextUtils.equals(v6fVar.n, v6fVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new y8b(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.d == v6fVar2.d) {
            return true;
        }
        return false;
    }
}
