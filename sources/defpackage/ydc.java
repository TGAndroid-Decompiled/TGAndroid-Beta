package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class ydc extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, cd6 cd6Var, View.OnClickListener onClickListener2) {
        zhc M = zhc.M(ydc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = cd6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        cd6 cd6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        zdc zdcVar = (zdc) view;
        CharSequence charSequence = zhcVar.m;
        boolean z4 = zhcVar.f;
        View.OnClickListener onClickListener = zhcVar.E;
        Object obj = zhcVar.H;
        if (obj != null) {
            cd6Var = (cd6) obj;
        } else {
            cd6Var = null;
        }
        boolean z5 = zhcVar.u;
        View.OnClickListener onClickListener2 = zhcVar.F;
        ImageView imageView2 = zdcVar.n;
        TextView textView = zdcVar.d;
        wdc wdcVar = zdcVar.c;
        xdc xdcVar = zdcVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        oh6[] oh6VarArr = (oh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), oh6.class);
        if (oh6VarArr != null) {
            while (i5 < oh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(oh6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(oh6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(oh6VarArr[i5]);
                int i6 = i5;
                oh6 oh6Var = oh6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                oh6 oh6Var2 = new oh6(xdcVar, oh6Var.a, oh6Var.d, null);
                oh6 oh6Var3 = oh6VarArr[i6];
                oh6Var2.f = oh6Var3.f;
                oh6Var2.h = oh6Var3.h;
                oh6Var2.n = oh6Var3.n;
                if (oh6Var3.n && hp2.h(vxb.u0(vxb.A6, zdcVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, oh6VarArr[i6].h);
                    imageView = imageView2;
                    oh6Var2.a(vxb.p1(Math.min(1.0f, 0.07f / max), -1), vxb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(oh6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (zdcVar.h && !z4) {
            z2 = 0;
            wdcVar.setVisibility(0);
            xdcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = wdcVar.animate().alpha(0.0f).withEndAction(new vtb(zdcVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            xdcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            wdcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xdcVar.setVisibility(i2);
        }
        zdcVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        zdcVar.setClipChildren(z4);
        wdcVar.setText(spannableStringBuilder);
        xdcVar.setText(spannableStringBuilder);
        if (!z7 && (oh6VarArr == null || oh6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        xdcVar.setTextIsSelectable(z3);
        xdcVar.setOnLinkPressListener(cd6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        zdcVar.b = z;
        zdcVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (TextUtils.equals(zhcVar.m, zhcVar2.m) && zhcVar.f == zhcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new zdc(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
