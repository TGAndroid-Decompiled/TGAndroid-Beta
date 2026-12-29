package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class xh1 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = v6fVar.H;
        int i5 = 0;
        if (obj instanceof yzb) {
            yh1 yh1Var = (yh1) view;
            yzb yzbVar = (yzb) obj;
            boolean z2 = v6fVar.s;
            ule uleVar = yh1Var.b;
            View view2 = yh1Var.e;
            ImageView imageView = yh1Var.f;
            k2d b2 = mk7.w1(yh1Var.a).b2(Long.valueOf(yzbVar.bot_id));
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.p(b2);
            yh1Var.c.g(b2, sd0Var);
            TextView textView = yh1Var.h;
            textView.setText(oz3.m(faf.r(b2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (yzbVar.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                gk4 gk4Var = new gk4();
                int i6 = yle.dk;
                gk4Var.f = yle.u0(i6, null);
                gk4Var.r = i6;
                gk4Var.s = null;
                gk4Var.n = true;
                gk4Var.w = dc.R0(yzbVar.commission_permille);
                if (gk4Var.c != null) {
                    gk4Var.c = null;
                    gk4Var.a();
                }
                spannableStringBuilder.setSpan(gk4Var, 1, 2, 33);
            }
            int i7 = yzbVar.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131748622, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) fj6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) fj6.G(i7, "Months", new Object[0]));
            }
            yh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = yh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            yh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = nm.M(9.665f);
            if (yzbVar.revoked) {
                i2 = yle.fk;
            } else {
                i2 = yle.dk;
            }
            ShapeDrawable I = yle.I(M, yle.u0(i2, uleVar));
            if (yzbVar.revoked) {
                i3 = yle.fk;
            } else {
                i3 = yle.dk;
            }
            wme M2 = ane.M(i3);
            view2.setBackground(I);
            ane.j(view2, I, M2, null, uleVar);
            if (yzbVar.revoked) {
                i4 = 2131232221;
            } else {
                i4 = 2131232215;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (yzbVar.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (yzbVar.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            yh1Var.s = z;
            yh1Var.setWillNotDraw(!z);
        } else if (obj instanceof ctc) {
            yh1 yh1Var2 = (yh1) view;
            ctc ctcVar = (ctc) obj;
            boolean z3 = v6fVar.s;
            k2d b22 = mk7.w1(yh1Var2.a).b2(Long.valueOf(ctcVar.bot_id));
            sd0 sd0Var2 = new sd0((ule) null);
            sd0Var2.p(b22);
            yh1Var2.c.g(b22, sd0Var2);
            yh1Var2.h.setText(faf.r(b22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (ctcVar.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                gk4 gk4Var2 = new gk4();
                int i8 = yle.dk;
                gk4Var2.f = yle.u0(i8, null);
                gk4Var2.r = i8;
                gk4Var2.s = null;
                gk4Var2.n = true;
                gk4Var2.w = dc.R0(ctcVar.commission_permille);
                if (gk4Var2.c != null) {
                    gk4Var2.c = null;
                    gk4Var2.a();
                }
                spannableStringBuilder2.setSpan(gk4Var2, 1, 2, 33);
            }
            int i9 = ctcVar.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) fj6.M0(2131748622, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) fj6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) fj6.G(i9, "Months", new Object[0]));
            }
            yh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = yh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            yh1Var2.d.setVisibility(8);
            yh1Var2.f.setVisibility(8);
            yh1Var2.e.setVisibility(8);
            yh1Var2.s = z;
            yh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new yh1(i, uleVar, context);
    }
}
