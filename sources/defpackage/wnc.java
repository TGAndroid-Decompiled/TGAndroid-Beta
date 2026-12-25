package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class wnc extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, sj6 sj6Var, View.OnClickListener onClickListener2) {
        yrc M = yrc.M(wnc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = sj6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        sj6 sj6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        xnc xncVar = (xnc) view;
        CharSequence charSequence = yrcVar.m;
        boolean z4 = yrcVar.f;
        View.OnClickListener onClickListener = yrcVar.E;
        Object obj = yrcVar.H;
        if (obj != null) {
            sj6Var = (sj6) obj;
        } else {
            sj6Var = null;
        }
        boolean z5 = yrcVar.u;
        View.OnClickListener onClickListener2 = yrcVar.F;
        ImageView imageView2 = xncVar.n;
        TextView textView = xncVar.d;
        unc uncVar = xncVar.c;
        vnc vncVar = xncVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = co.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        do6[] do6VarArr = (do6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), do6.class);
        if (do6VarArr != null) {
            while (i5 < do6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(do6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(do6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(do6VarArr[i5]);
                int i6 = i5;
                do6 do6Var = do6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                do6 do6Var2 = new do6(vncVar, do6Var.a, do6Var.d, null);
                do6 do6Var3 = do6VarArr[i6];
                do6Var2.f = do6Var3.f;
                do6Var2.h = do6Var3.h;
                do6Var2.n = do6Var3.n;
                if (do6Var3.n && mr2.h(d7c.u0(d7c.A6, xncVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, do6VarArr[i6].h);
                    imageView = imageView2;
                    do6Var2.a(d7c.q1(Math.min(1.0f, 0.07f / max), -1), d7c.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(do6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (xncVar.h && !z4) {
            z2 = 0;
            uncVar.setVisibility(0);
            vncVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = uncVar.animate().alpha(0.0f).withEndAction(new ulc(xncVar, (byte) 2));
            TimeInterpolator timeInterpolator = k93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            vncVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            uncVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            vncVar.setVisibility(i2);
        }
        xncVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        xncVar.setClipChildren(z4);
        uncVar.setText(spannableStringBuilder);
        vncVar.setText(spannableStringBuilder);
        if (!z7 && (do6VarArr == null || do6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        vncVar.setTextIsSelectable(z3);
        vncVar.setOnLinkPressListener(sj6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        xncVar.b = z;
        xncVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (TextUtils.equals(yrcVar.m, yrcVar2.m) && yrcVar.f == yrcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new xnc(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
