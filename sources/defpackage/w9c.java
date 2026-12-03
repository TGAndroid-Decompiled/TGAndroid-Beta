package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class w9c extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, la6 la6Var, View.OnClickListener onClickListener2) {
        bec L = bec.L(w9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = la6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        la6 la6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        x9c x9cVar = (x9c) view;
        CharSequence charSequence = becVar.m;
        boolean z4 = becVar.f;
        View.OnClickListener onClickListener = becVar.E;
        Object obj = becVar.H;
        if (obj != null) {
            la6Var = (la6) obj;
        } else {
            la6Var = null;
        }
        boolean z5 = becVar.u;
        View.OnClickListener onClickListener2 = becVar.F;
        ImageView imageView2 = x9cVar.n;
        TextView textView = x9cVar.d;
        u9c u9cVar = x9cVar.c;
        v9c v9cVar = x9cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = om.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        xe6[] xe6VarArr = (xe6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xe6.class);
        if (xe6VarArr != null) {
            while (i5 < xe6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xe6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xe6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(xe6VarArr[i5]);
                int i6 = i5;
                xe6 xe6Var = xe6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                xe6 xe6Var2 = new xe6(v9cVar, xe6Var.a, xe6Var.d, null);
                xe6 xe6Var3 = xe6VarArr[i6];
                xe6Var2.f = xe6Var3.f;
                xe6Var2.h = xe6Var3.h;
                xe6Var2.n = xe6Var3.n;
                if (xe6Var3.n && lo2.h(wtb.v0(wtb.G6, x9cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, xe6VarArr[i6].h);
                    imageView = imageView2;
                    xe6Var2.a(wtb.p1(Math.min(1.0f, 0.07f / max), -1), wtb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(xe6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (x9cVar.h && !z4) {
            z2 = 0;
            u9cVar.setVisibility(0);
            v9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = u9cVar.animate().alpha(0.0f).withEndAction(new cyb(x9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            v9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            u9cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            v9cVar.setVisibility(i2);
        }
        x9cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        x9cVar.setClipChildren(z4);
        u9cVar.setText(spannableStringBuilder);
        v9cVar.setText(spannableStringBuilder);
        if (!z7 && (xe6VarArr == null || xe6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        v9cVar.setTextIsSelectable(z3);
        v9cVar.setOnLinkPressListener(la6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        x9cVar.b = z;
        x9cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (TextUtils.equals(becVar.m, becVar2.m) && becVar.f == becVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new x9c(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
