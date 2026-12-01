package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class z8c extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, s96 s96Var, View.OnClickListener onClickListener2) {
        cdc K = cdc.K(z8c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = s96Var;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        s96 s96Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        a9c a9cVar = (a9c) view;
        CharSequence charSequence = cdcVar.m;
        boolean z4 = cdcVar.f;
        View.OnClickListener onClickListener = cdcVar.E;
        Object obj = cdcVar.H;
        if (obj != null) {
            s96Var = (s96) obj;
        } else {
            s96Var = null;
        }
        boolean z5 = cdcVar.u;
        View.OnClickListener onClickListener2 = cdcVar.F;
        ImageView imageView2 = a9cVar.n;
        TextView textView = a9cVar.d;
        x8c x8cVar = a9cVar.c;
        y8c y8cVar = a9cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = gm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        de6[] de6VarArr = (de6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), de6.class);
        if (de6VarArr != null) {
            while (i5 < de6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(de6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(de6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(de6VarArr[i5]);
                int i6 = i5;
                de6 de6Var = de6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                de6 de6Var2 = new de6(y8cVar, de6Var.a, de6Var.d, null);
                de6 de6Var3 = de6VarArr[i6];
                de6Var2.f = de6Var3.f;
                de6Var2.h = de6Var3.h;
                de6Var2.n = de6Var3.n;
                if (de6Var3.n && yn2.h(zsb.v0(zsb.G6, a9cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, de6VarArr[i6].h);
                    imageView = imageView2;
                    de6Var2.a(zsb.p1(Math.min(1.0f, 0.07f / max), -1), zsb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(de6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (a9cVar.h && !z4) {
            z2 = 0;
            x8cVar.setVisibility(0);
            y8cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = x8cVar.animate().alpha(0.0f).withEndAction(new cxb(a9cVar, (byte) 9));
            TimeInterpolator timeInterpolator = q53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            y8cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            x8cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            y8cVar.setVisibility(i2);
        }
        a9cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        a9cVar.setClipChildren(z4);
        x8cVar.setText(spannableStringBuilder);
        y8cVar.setText(spannableStringBuilder);
        if (!z7 && (de6VarArr == null || de6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        y8cVar.setTextIsSelectable(z3);
        y8cVar.setOnLinkPressListener(s96Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        a9cVar.b = z;
        a9cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (TextUtils.equals(cdcVar.m, cdcVar2.m) && cdcVar.f == cdcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new a9c(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
