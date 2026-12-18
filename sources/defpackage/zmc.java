package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class zmc extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, li6 li6Var, View.OnClickListener onClickListener2) {
        zqc M = zqc.M(zmc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = li6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        li6 li6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        anc ancVar = (anc) view;
        CharSequence charSequence = zqcVar.m;
        boolean z4 = zqcVar.f;
        View.OnClickListener onClickListener = zqcVar.E;
        Object obj = zqcVar.H;
        if (obj != null) {
            li6Var = (li6) obj;
        } else {
            li6Var = null;
        }
        boolean z5 = zqcVar.u;
        View.OnClickListener onClickListener2 = zqcVar.F;
        ImageView imageView2 = ancVar.n;
        TextView textView = ancVar.d;
        xmc xmcVar = ancVar.c;
        ymc ymcVar = ancVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = cn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        xm6[] xm6VarArr = (xm6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xm6.class);
        if (xm6VarArr != null) {
            while (i5 < xm6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xm6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xm6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(xm6VarArr[i5]);
                int i6 = i5;
                xm6 xm6Var = xm6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                xm6 xm6Var2 = new xm6(ymcVar, xm6Var.a, xm6Var.d, null);
                xm6 xm6Var3 = xm6VarArr[i6];
                xm6Var2.f = xm6Var3.f;
                xm6Var2.h = xm6Var3.h;
                xm6Var2.n = xm6Var3.n;
                if (xm6Var3.n && lq2.h(j6c.u0(j6c.A6, ancVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, xm6VarArr[i6].h);
                    imageView = imageView2;
                    xm6Var2.a(j6c.p1(Math.min(1.0f, 0.07f / max), -1), j6c.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(xm6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (ancVar.h && !z4) {
            z2 = 0;
            xmcVar.setVisibility(0);
            ymcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = xmcVar.animate().alpha(0.0f).withEndAction(new stb(ancVar, (byte) 27));
            TimeInterpolator timeInterpolator = i83.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            ymcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            xmcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ymcVar.setVisibility(i2);
        }
        ancVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        ancVar.setClipChildren(z4);
        xmcVar.setText(spannableStringBuilder);
        ymcVar.setText(spannableStringBuilder);
        if (!z7 && (xm6VarArr == null || xm6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        ymcVar.setTextIsSelectable(z3);
        ymcVar.setOnLinkPressListener(li6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        ancVar.b = z;
        ancVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (TextUtils.equals(zqcVar.m, zqcVar2.m) && zqcVar.f == zqcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new anc(context, f6cVar);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
