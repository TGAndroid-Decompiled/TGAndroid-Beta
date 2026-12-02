package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class x9c extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, ma6 ma6Var, View.OnClickListener onClickListener2) {
        cec L = cec.L(x9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = ma6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ma6 ma6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        y9c y9cVar = (y9c) view;
        CharSequence charSequence = cecVar.m;
        boolean z4 = cecVar.f;
        View.OnClickListener onClickListener = cecVar.E;
        Object obj = cecVar.H;
        if (obj != null) {
            ma6Var = (ma6) obj;
        } else {
            ma6Var = null;
        }
        boolean z5 = cecVar.u;
        View.OnClickListener onClickListener2 = cecVar.F;
        ImageView imageView2 = y9cVar.n;
        TextView textView = y9cVar.d;
        v9c v9cVar = y9cVar.c;
        w9c w9cVar = y9cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = om.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        ye6[] ye6VarArr = (ye6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ye6.class);
        if (ye6VarArr != null) {
            while (i5 < ye6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(ye6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(ye6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(ye6VarArr[i5]);
                int i6 = i5;
                ye6 ye6Var = ye6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                ye6 ye6Var2 = new ye6(w9cVar, ye6Var.a, ye6Var.d, null);
                ye6 ye6Var3 = ye6VarArr[i6];
                ye6Var2.f = ye6Var3.f;
                ye6Var2.h = ye6Var3.h;
                ye6Var2.n = ye6Var3.n;
                if (ye6Var3.n && lo2.h(xtb.v0(xtb.G6, y9cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, ye6VarArr[i6].h);
                    imageView = imageView2;
                    ye6Var2.a(xtb.p1(Math.min(1.0f, 0.07f / max), -1), xtb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(ye6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (y9cVar.h && !z4) {
            z2 = 0;
            v9cVar.setVisibility(0);
            w9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = v9cVar.animate().alpha(0.0f).withEndAction(new dyb(y9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            w9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            v9cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            w9cVar.setVisibility(i2);
        }
        y9cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        y9cVar.setClipChildren(z4);
        v9cVar.setText(spannableStringBuilder);
        w9cVar.setText(spannableStringBuilder);
        if (!z7 && (ye6VarArr == null || ye6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        w9cVar.setTextIsSelectable(z3);
        w9cVar.setOnLinkPressListener(ma6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        y9cVar.b = z;
        y9cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (TextUtils.equals(cecVar.m, cecVar2.m) && cecVar.f == cecVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new y9c(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
