package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class z3b extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        hdc L = hdc.L(z3b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ue6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        float f;
        a4b a4bVar = (a4b) view;
        int i = hdcVar.A;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        hn hnVar = a4bVar.e;
        TextView textView = a4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        a4bVar.n = i;
        if (!equals) {
            a4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (a4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                a4bVar.f = spannableString;
                spannableString.setSpan(new de6(gl.M(55.0f), hnVar), 0, a4bVar.f.length(), 33);
            }
            charSequence2 = a4bVar.f;
        }
        hnVar.setText(charSequence2);
        if (ue6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        a4bVar.h = z;
        a4bVar.invalidate();
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.A == hdcVar2.A && hdcVar.d == hdcVar2.d && TextUtils.equals(hdcVar.n, hdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new a4b(context, atbVar);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.d == hdcVar2.d) {
            return true;
        }
        return false;
    }
}
