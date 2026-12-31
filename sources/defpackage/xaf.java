package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class xaf extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, z96 z96Var, View.OnClickListener onClickListener2) {
        aff M = aff.M(xaf.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = z96Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        z96 z96Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        yaf yafVar = (yaf) view;
        CharSequence charSequence = affVar.m;
        boolean z4 = affVar.f;
        View.OnClickListener onClickListener = affVar.E;
        Object obj = affVar.H;
        if (obj != null) {
            z96Var = (z96) obj;
        } else {
            z96Var = null;
        }
        boolean z5 = affVar.u;
        View.OnClickListener onClickListener2 = affVar.F;
        ImageView imageView2 = yafVar.n;
        TextView textView = yafVar.d;
        vaf vafVar = yafVar.c;
        waf wafVar = yafVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = pn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        je6[] je6VarArr = (je6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), je6.class);
        if (je6VarArr != null) {
            while (i5 < je6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(je6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(je6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(je6VarArr[i5]);
                int i6 = i5;
                je6 je6Var = je6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                je6 je6Var2 = new je6(wafVar, je6Var.a, je6Var.d, null);
                je6 je6Var3 = je6VarArr[i6];
                je6Var2.f = je6Var3.f;
                je6Var2.h = je6Var3.h;
                je6Var2.n = je6Var3.n;
                if (je6Var3.n && en2.h(ave.u0(ave.A6, yafVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, je6VarArr[i6].h);
                    imageView = imageView2;
                    je6Var2.a(ave.q1(Math.min(1.0f, 0.07f / max), -1), ave.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(je6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (yafVar.h && !z4) {
            z2 = 0;
            vafVar.setVisibility(0);
            wafVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = vafVar.animate().alpha(0.0f).withEndAction(new u8f(yafVar, (byte) 4));
            TimeInterpolator timeInterpolator = t43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            wafVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            vafVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wafVar.setVisibility(i2);
        }
        yafVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        yafVar.setClipChildren(z4);
        vafVar.setText(spannableStringBuilder);
        wafVar.setText(spannableStringBuilder);
        if (!z7 && (je6VarArr == null || je6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        wafVar.setTextIsSelectable(z3);
        wafVar.setOnLinkPressListener(z96Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        yafVar.b = z;
        yafVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (TextUtils.equals(affVar.m, affVar2.m) && affVar.f == affVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new yaf(context, wueVar);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
