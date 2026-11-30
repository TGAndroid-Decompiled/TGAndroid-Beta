package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class x7c extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, u86 u86Var, View.OnClickListener onClickListener2) {
        acc K = acc.K(x7c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = u86Var;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        u86 u86Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        y7c y7cVar = (y7c) view;
        CharSequence charSequence = accVar.m;
        boolean z4 = accVar.f;
        View.OnClickListener onClickListener = accVar.E;
        Object obj = accVar.H;
        if (obj != null) {
            u86Var = (u86) obj;
        } else {
            u86Var = null;
        }
        boolean z5 = accVar.u;
        View.OnClickListener onClickListener2 = accVar.F;
        ImageView imageView2 = y7cVar.n;
        TextView textView = y7cVar.d;
        v7c v7cVar = y7cVar.c;
        w7c w7cVar = y7cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = hm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        gd6[] gd6VarArr = (gd6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gd6.class);
        if (gd6VarArr != null) {
            while (i5 < gd6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(gd6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(gd6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(gd6VarArr[i5]);
                int i6 = i5;
                gd6 gd6Var = gd6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                gd6 gd6Var2 = new gd6(w7cVar, gd6Var.a, gd6Var.d, null);
                gd6 gd6Var3 = gd6VarArr[i6];
                gd6Var2.f = gd6Var3.f;
                gd6Var2.h = gd6Var3.h;
                gd6Var2.n = gd6Var3.n;
                if (gd6Var3.n && fn2.h(xrb.v0(xrb.G6, y7cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, gd6VarArr[i6].h);
                    imageView = imageView2;
                    gd6Var2.a(xrb.p1(Math.min(1.0f, 0.07f / max), -1), xrb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(gd6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (y7cVar.h && !z4) {
            z2 = 0;
            v7cVar.setVisibility(0);
            w7cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = v7cVar.animate().alpha(0.0f).withEndAction(new y1c(y7cVar, (byte) 5));
            TimeInterpolator timeInterpolator = v43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            w7cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            v7cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            w7cVar.setVisibility(i2);
        }
        y7cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        y7cVar.setClipChildren(z4);
        v7cVar.setText(spannableStringBuilder);
        w7cVar.setText(spannableStringBuilder);
        if (!z7 && (gd6VarArr == null || gd6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        w7cVar.setTextIsSelectable(z3);
        w7cVar.setOnLinkPressListener(u86Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        y7cVar.b = z;
        y7cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (TextUtils.equals(accVar.m, accVar2.m) && accVar.f == accVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new y7c(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
