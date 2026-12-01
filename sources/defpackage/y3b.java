package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class y3b extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    public static fdc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        fdc L = fdc.L(y3b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ve6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = ni0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        L.n = e;
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        float f;
        z3b z3bVar = (z3b) view;
        int i = fdcVar.A;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        hn hnVar = z3bVar.e;
        TextView textView = z3bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        z3bVar.n = i;
        if (!equals) {
            z3bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (z3bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                z3bVar.f = spannableString;
                spannableString.setSpan(new ee6(gl.M(55.0f), hnVar), 0, z3bVar.f.length(), 33);
            }
            charSequence2 = z3bVar.f;
        }
        hnVar.setText(charSequence2);
        if (ve6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        z3bVar.h = z;
        z3bVar.invalidate();
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.A == fdcVar2.A && fdcVar.d == fdcVar2.d && TextUtils.equals(fdcVar.n, fdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z3b(context, ysbVar);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }
}
